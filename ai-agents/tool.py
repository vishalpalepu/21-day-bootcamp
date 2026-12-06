import wikipedia
from langchain_community.tools import WikipediaQueryRun, DuckDuckGoSearchResults
from langchain_community.utilities import DuckDuckGoSearchAPIWrapper, WikipediaAPIWrapper
from langchain_core.tools import Tool
from datetime import datetime

wikipedia.API_URL = "https://en.wikipedia.org/w/api.php"
wikipedia.set_user_agent("ResearchAssistant/1.0 (https://example.com)")

search = DuckDuckGoSearchResults()
search_tool = Tool(
    name="search",
    func=search.run,
    description="Search The Web for latest information.",
)

api_wrapper = WikipediaAPIWrapper(top_k_results=1, doc_content_chars_max=1000)
search_tool_wiki = WikipediaQueryRun(api_wrapper=api_wrapper)