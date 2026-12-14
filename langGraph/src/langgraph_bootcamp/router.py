"""Equivalent Python script for Notebooks/8_Router.ipynb."""

from functools import partial
import os
import sys
from typing import Literal

from dotenv import load_dotenv
from langchain_ollama import ChatOllama
from langgraph.graph import END, START, StateGraph
from pydantic import BaseModel, Field

load_dotenv(override=True)


class RouteDecision(BaseModel):
    """Structured routing decision produced by the classifier LLM."""

    category: Literal["insta", "x", "linkedin"] = Field(
        ...,
        description="Target social media platform for the post.",
    )
    topic: str = Field(description="Suitable topic extracted for the post.")


class RouterState(BaseModel):
    """Shared graph state for routing and post generation."""

    input: str = Field(description="The user input prompt.")
    category: str = Field(default="", description="The chosen platform category.")
    topic: str = Field(default="", description="The topic of the post.")
    post: str = Field(default="", description="The generated post content.")


PLATFORM_SPECS: dict[str, tuple[str, str]] = {
    "insta": (
        "create_post_insta",
        "professional post on {topic} for instagram. keep it casual and entertaining",
    ),
    "x": (
        "create_post_x",
        "professional post on {topic} for x. keep it short and engaging",
    ),
    "linkedin": (
        "create_post_Linkedin",
        "professional post on {topic} for Linkedin",
    ),
}

ROUTE_MAP = {category: node_name for category, (node_name, _) in PLATFORM_SPECS.items()}


def create_llm() -> ChatOllama:
    """Create the configured local Ollama chat model."""
    return ChatOllama(
        model=os.getenv("MODEL", "gemma4:e4b"),
        base_url=os.getenv("BASE_URL", "http://localhost:11434"),
    )


def decider(state: RouterState, llm_with_schema) -> dict[str, str]:
    """Classify the user's request into a target platform and topic."""
    response = llm_with_schema.invoke(state.input)
    return {
        "category": response.category,
        "topic": response.topic,
    }


def generate_post(state: RouterState, llm: ChatOllama, prompt_template: str) -> dict[str, str]:
    """Generate a platform-specific post for the extracted topic."""
    prompt = f"Create a {prompt_template.format(topic=state.topic)}"
    post = llm.invoke(prompt).content
    return {"post": str(post)}


def route_condition(state: RouterState) -> str:
    """Return the next node name corresponding to the decided category."""
    target = ROUTE_MAP.get(state.category)
    if target is None:
        raise ValueError(f"Unsupported category: {state.category}")
    return target


def build_router_graph(llm: ChatOllama | None = None):
    """Build and compile the LangGraph router workflow."""
    model = llm or create_llm()
    llm_with_schema = model.with_structured_output(RouteDecision)

    graph = StateGraph(RouterState)
    graph.add_node("decider_node", partial(decider, llm_with_schema=llm_with_schema))
    graph.add_edge(START, "decider_node")

    branch_map = {node_name: node_name for node_name in ROUTE_MAP.values()}
    for node_name, prompt_template in PLATFORM_SPECS.values():
        graph.add_node(
            node_name,
            partial(generate_post, llm=model, prompt_template=prompt_template),
        )
        graph.add_edge(node_name, END)

    graph.add_conditional_edges("decider_node", route_condition, branch_map)
    return graph.compile()


if __name__ == "__main__":
    user_input = (
        " ".join(sys.argv[1:])
        if len(sys.argv) > 1
        else "Generate a post about the importance of digital life and social life which is entertaining"
    )
    router_graph = build_router_graph()
    result = router_graph.invoke({"input": user_input})
    print("Category:", result["category"])
    print("Topic:", result["topic"])
    print("\nPost:\n", result["post"])
