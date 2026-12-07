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

### Day 3 — December 7, 2026 (Java OOP, Lambdas & Spring Boot REST API)

Practiced Java abstraction, ordering, and lambdas, and built a Spring Boot REST API with in-memory CRUD operations and `MockMvc` integration tests.

**Topics Covered:**
- **Abstract Classes & Constructors:** Defined an abstract `BankAccount` class with constructor initialization, concrete `deposit` logic, and an abstract `withdraw` method implemented by `SavingsAccount` with `super(...)` and minimum balance validation
- **Object Ordering & Lambdas:** Implemented `Comparable<Student>` (`compareTo` with `Integer.compare`) for `Collections.sort`, and created a `Runnable` task using lambda syntax
- **Spring Boot Project Setup:** Configured a Maven Spring Boot `4.2.0` project targeting Java 27 (`spring-boot-starter-webmvc`, `spring-boot-starter-webmvc-test`)
- **REST Controllers & Service Layer:** Built `HelloController` (`GET /hello`) and `StudentController` (`/api/students` `POST`, `GET`, `GET /{Id}`, `PUT /{id}`, `DELETE /{id}`) backed by `StudentService` (`@Service`) with an in-memory `ArrayList`, auto-incrementing IDs, and `IllegalArgumentException` checks
- **Integration Testing:** Verified `POST /api/students`, `GET /api/students/1`, and `GET /hello` using `@SpringBootTest` and `MockMvc`

**Files Added:**
- [`java/Day-3/main.java`](java/Day-3/main.java) — `BankAccount`/`SavingsAccount` abstraction demo, `Comparable<Student>` sorting, and `Runnable` lambda
- [`java/springboot-demo/pom.xml`](java/springboot-demo/pom.xml) — Maven build configuration for Spring Boot 4.2.0 and Java 27
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/SpringbootDemoApplication.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/SpringbootDemoApplication.java) — Spring Boot application entry point
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/controller/HelloController.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/controller/HelloController.java) — Sample `/hello` REST controller
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/controller/StudentController.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/controller/StudentController.java) — CRUD REST endpoints under `/api/students`
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/model/Student.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/model/Student.java) — `Student` POJO (`id`, `name`, `email`)
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/service/StudentService.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/service/StudentService.java) — In-memory student storage and CRUD business logic
- [`java/springboot-demo/src/test/java/com/example/springboot_demo/controller/StudentControllerTest.java`](java/springboot-demo/src/test/java/com/example/springboot_demo/controller/StudentControllerTest.java) — `@SpringBootTest` + `MockMvc` endpoint tests

### Day 4 — December 8, 2026 (LangGraph Project Setup & Notebook Basics)

Initialized the `langGraph` Python workspace with `uv` and started a Jupyter notebook for environment configuration and local Ollama connectivity.

**Topics Covered:**
- **`uv` Environment & Dependencies:** Set up a Python `>=3.12` package structure (`pyproject.toml`, `uv.lock`, exported `requirements.txt`) with `langchain-core`, `langchain-ollama`, `langchain-openai`, `dotenv`, and `ipykernel`
- **Notebook Env & Local LLM Testing:** Added `.env` validation (`MODEL`, `BASE_URL`, `API_KEY`) via `dotenv.load_dotenv()` and tested `ChatOllama` (`gemma4:e4b` at `http://localhost:11434/v1`) with connection error handling

**Files Added:**
- [`langGraph/pyproject.toml`](langGraph/pyproject.toml) — `uv` project configuration and dependencies
- [`langGraph/requirements.txt`](langGraph/requirements.txt) — Exported pinned dependencies from `uv`
- [`langGraph/src/langgraph/__init__.py`](langGraph/src/langgraph/__init__.py) — Package entry point
- [`langGraph/1_basics.ipynb`](langGraph/1_basics.ipynb) — Initial notebook for `.env` verification and `ChatOllama` invocation

