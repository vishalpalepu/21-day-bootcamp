# 21-Day Engineering Bootcamp

Daily learning log and hands-on coding exercises for the 21-Day Engineering Bootcamp.

## Progress Log

### Day 1 — December 5, 2026 (Java Fundamentals & Practical Exercises)

Completed Day 1 core Java concepts and 6 practical exercises.

**Topics Covered:**
- **Interfaces & Default Methods:** Abstraction via interfaces and `default` method implementations (`Polygon`, `Rectangle`)
- **Annotations:** Compile-time method overriding checks with `@Override`
- **Generics:** Type-safe parameterized wrapper class (`ApiResponse<T>`)
- **Exceptions:** Custom unchecked exceptions extending `RuntimeException` (`InsufficientBalanceException`) and input validation (`IllegalArgumentException`)
- **Records:** Immutable data carriers (`Transaction`, `Customer`) with compact constructor validation
- **Encapsulation & Polymorphism:** `Account` with private balance and deposit/withdraw guards; `PaymentProcessor` interface with `UpiPaymentProcessor` and `CardPaymentProcessor`
- **Streams & Optional:** Filtering and aggregating collections with Java Streams (`filter`, `mapToDouble`, `sum`, `findFirst`) and safe lookups with `Optional` (`orElseThrow()`)

**Files Added:**
- [`java/Main.java`](java/Main.java) — `Polygon` interface with default method and `Rectangle` implementation
- [`java/Api.java`](java/Api.java) — Generic `ApiResponse<T>` wrapper demo
- [`java/practise/InsufficientBalanceException.java`](java/practise/InsufficientBalanceException.java) — Custom `RuntimeException` for overdraft handling
- [`java/practise/BankAccountEncapsulation.java`](java/practise/BankAccountEncapsulation.java) — `Account` encapsulation, `PaymentProcessor` implementations, and `Transaction` stream filtering
- [`java/practise/CustomerRecordDemo.java`](java/practise/CustomerRecordDemo.java) — `Customer` record with compact constructor validation and `Optional` lookup

### Day 2 — December 6, 2026 (AI Agents with LangChain & Local Ollama)

Built a tool-calling AI research assistant in Python using LangChain and a local Ollama model (`gemma4:e4b`).

**Topics Covered:**
- **Python Environment & Config:** Configured a virtual environment (`venv`), dependency management (`requirements.txt`), `.env` loading via `python-dotenv`, and updated [`.gitignore`](.gitignore) for Python/env artifacts
- **Local LLM Integration:** Connected `ChatOpenAI` (`langchain-openai`) to a local `gemma4:e4b` model via Ollama's OpenAI-compatible endpoint (`http://localhost:11434/v1`)
- **Structured Outputs & Error Handling:** Defined a `ResearchResponse` schema (`topic`, `summary`, `sources`, `tools_used`) with Pydantic `BaseModel`, formatted model output using `PydanticOutputParser`, and handled parsing errors with `try`/`except`
- **Prompt Templates & Agents:** Built a `ChatPromptTemplate` with `chat_history` and `agent_scratchpad` placeholders, and wired `create_tool_calling_agent` + `AgentExecutor` (`langchain_classic.agents` in LangChain v1.x)
- **Agent Tools (`langchain_core.tools` & `langchain_community`):** Integrated live web search (`DuckDuckGoSearchResults` + `ddgs` wrapped in `Tool`) and Wikipedia lookup (`WikipediaQueryRun` + `WikipediaAPIWrapper` with HTTPS API URL and custom `User-Agent`)

**Files Added:**
- [`ai-agents/main.py`](ai-agents/main.py) — Tool-calling research agent using local `gemma4:e4b`, `ChatPromptTemplate`, `PydanticOutputParser`, and `AgentExecutor`
- [`ai-agents/tool.py`](ai-agents/tool.py) — DuckDuckGo web search (`search_tool`) and Wikipedia (`search_tool_wiki`) tool setup
- [`ai-agents/requirements.txt`](ai-agents/requirements.txt) — Python dependencies for the AI agents project

