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

### Day 5 — December 9, 2026 (LangGraph StateGraph, Pydantic Schemas & Messages)

Built and visualized LangGraph workflows in Jupyter notebooks using `TypedDict`, Pydantic `BaseModel`, and LangChain message objects backed by local `ChatOllama` (`gemma4:e4b`).

**Topics Covered:**
- **Package & Dependency Fix:** Renamed the Python package from `langgraph` to `langgraph-bootcamp` to avoid shadowing the `langgraph` library import, added `langgraph>=1.3.0` to `pyproject.toml`, and organized notebooks under `langGraph/Notebooks/`
- **Basic `StateGraph` with `TypedDict`:** Defined a `TypedDict` state schema (`name`, `message`), built a `welcome` node invoking `ChatOllama`, wired `START -> welcome -> END`, visualized the graph with `draw_mermaid_png()`, and ran `first_graph.invoke(...)`
- **Multi-Node Workflow with Pydantic `BaseModel`:** Created a validated `BaseModel` state schema (`topic`, `post`, `curated_post` with `Field` descriptions) and chained two LLM nodes (`create_post -> curate_post`, calling `model_dump()` on state) to draft a LinkedIn post and curate it into respectful Gen-Z slang
- **Manual Message History:** Built a `messages_manual` state graph passing `HumanMessage` input and appending `AIMessage` responses across `create_post` and `curate_post` nodes

**Files Added / Updated:**
- [`langGraph/pyproject.toml`](langGraph/pyproject.toml) & [`langGraph/uv.lock`](langGraph/uv.lock) — Renamed project to `langgraph-bootcamp` and added `langgraph>=1.3.0`
- [`langGraph/src/langgraph_bootcamp/__init__.py`](langGraph/src/langgraph_bootcamp/__init__.py) — Renamed package directory to prevent import shadowing
- [`langGraph/Notebooks/1_basics.ipynb`](langGraph/Notebooks/1_basics.ipynb) — Single-node `TypedDict` `StateGraph` with Mermaid visualization and execution
- [`langGraph/Notebooks/2_Pydantic.ipynb`](langGraph/Notebooks/2_Pydantic.ipynb) — Two-node Pydantic `BaseModel` workflow (`create_post` -> `curate_post`)
- [`langGraph/Notebooks/3_messages.ipynb`](langGraph/Notebooks/3_messages.ipynb) — Message-list state graph using `HumanMessage` and `AIMessage`

### Day 6 — December 10, 2026 (Spring Data JPA, PostgreSQL & REST Persistence)

Connected the Spring Boot application to PostgreSQL using Spring Data JPA and migrated the `Customer` API from an in-memory list to persistent database storage.

**Topics Covered:**
- **PostgreSQL & JPA Configuration:** Added `spring-boot-starter-data-jpa` and the `postgresql` runtime driver in Maven, and configured the `banking_db` datasource, `spring.jpa.hibernate.ddl-auto=update`, and Hibernate SQL logging
- **JPA Entity Mapping:** Created the `Customer` entity (`@Entity`, `@Table(name = "customers")`) with `@Id`, `@GeneratedValue(strategy = GenerationType.IDENTITY)`, `name`, `email`, `phone`, and a no-argument constructor
- **Spring Data JPA Repositories:** Learned why repositories must be `interface`s extending `JpaRepository<Customer, Long>` (never `class`es, no mutable instance fields, and no method bodies or redundant CRUD signatures), inheriting `save`, `findAll`, `findById` (`Optional<Customer>`), `existsById`, `deleteById`, and `count` automatically at runtime
- **Service & Controller Wiring:** Replaced in-memory list storage in `CustomerService` with `CustomerRepository` (returning `Optional<Customer>` on lookup and `boolean` on `existsById` + `deleteById`), and updated `CustomerController` (`/api/customer`) to return `ResponseEntity` status codes (`201 Created`, `200 OK`, `204 No Content`, `404 Not Found`)

**Files Added / Updated:**
- [`java/springboot-demo/pom.xml`](java/springboot-demo/pom.xml) — Added `spring-boot-starter-data-jpa` and `postgresql` dependencies
- [`java/springboot-demo/src/main/resources/application.properties`](java/springboot-demo/src/main/resources/application.properties) — Configured PostgreSQL datasource (`banking_db`) and JPA Hibernate properties
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/Entity/Customer.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/Entity/Customer.java) — JPA `Customer` entity mapped to the `customers` table
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/repository/CustomerRepository.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/repository/CustomerRepository.java) — `JpaRepository<Customer, Long>` repository interface
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/service/CustomerService.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/service/CustomerService.java) — Database-backed CRUD service using `CustomerRepository`
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/controller/CustomerController.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/controller/CustomerController.java) — REST endpoints under `/api/customer` using `Entity.Customer` and proper HTTP status codes

### Day 7 — December 11, 2026 (JPA `@ManyToOne` Relationships, Account API & Docker PostgreSQL)

Extended the Spring Boot banking domain with an `Account` entity linked to `Customer`, wired its repository/service/controller layers, and updated datasource configuration for Docker PostgreSQL.

**Topics Covered:**
- **Docker PostgreSQL Port Configuration:** Updated `spring.datasource.url` to `jdbc:postgresql://localhost:5433/banking_db` so the app connects to the containerized PostgreSQL instance without conflicting with the local Windows PostgreSQL 17 service on port `5432`
- **JPA `@ManyToOne` Relationship & Monetary Precision:** Mapped the `Account` entity (`@Entity`, `@Table(name = "accounts")`) with unique `accountNumber`, `BigDecimal balance` (`precision = 15, scale = 2`), and a lazy `@ManyToOne(fetch = FetchType.LAZY)` foreign key (`@JoinColumn(name = "customer_id", nullable = false)`) pointing to `Customer`
- **Multi-Repository Service Logic:** Created `AccountRepository` (`JpaRepository<Account, Long>`) and `AccountService` injecting both `AccountRepository` and `CustomerRepository` to verify the owning `Customer` exists before saving an `Account`, plus lookup, existence check, and delete operations
- **Account REST API:** Built `AccountController` under `/api/accounts` supporting `GET`, `GET /{id}`, `POST /api/accounts?customerId=...` (`@RequestParam Long customerId` + `@RequestBody Account`, returning `201 Created`), and `DELETE /{id}` (`204 No Content` / `404 Not Found`)

**Files Added / Updated:**
- [`java/springboot-demo/src/main/resources/application.properties`](java/springboot-demo/src/main/resources/application.properties) — Pointed PostgreSQL datasource URL to `localhost:5433/banking_db`
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/Entity/Account.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/Entity/Account.java) — `Account` JPA entity with `BigDecimal` balance and `@ManyToOne` `Customer` association
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/repository/AccountRepository.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/repository/AccountRepository.java) — `JpaRepository<Account, Long>` interface
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/service/AccountService.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/service/AccountService.java) — Service linking `Account` to `Customer` and handling CRUD operations
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/controller/AccountController.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/controller/AccountController.java) — `/api/accounts` REST endpoints (`GET`, `POST`, `DELETE`)

### Day 9 — December 13, 2026 (LangGraph ReAct Agent, Spring Boot DTOs, Bean Validation & Global Exception Handling)

*(Skipped Day 8 — no work completed.)*

Explored prompt templates, LCEL chains, custom and community tools, tool binding with local Ollama (`gemma4:e4b`), and building a ReAct agent loop in LangGraph — then refactored the Spring Boot `Customer` API to use Request/Response DTOs, Jakarta Bean Validation, and centralized `@RestControllerAdvice` error handling.

**Topics Covered:**
- **Prompt Templates & LCEL Chains:** Built `ChatPromptTemplate.from_messages()` with `system`/`human` roles and chained prompts to `ChatOllama` using `my_prompt | llm`
- **Built-in & Custom Tools:** Configured `DuckDuckGoSearchRun` / `DuckDuckGoSearchResults` and `WikipediaQueryRun` (`WikipediaAPIWrapper`), and defined custom `@tool` functions (`personal_info`, `multiply`, `search_tool` / `wiki_search_tool`) with type hints and docstrings
- **Tool Binding & Execution Loop:** Bound tools to `ChatOllama` (`gemma4:e4b` via `llm.bind_tools(tools)`), inspected `response.tool_calls`, and executed tool calls manually with `ToolMessage`
- **LangGraph ReAct Agent:** Structured a `StateGraph` (`graph_schema` `TypedDict`) with `llm_node`, `tool_node`, and `is_tool_call` conditional routing between model reasoning and tool execution
- **DTO Pattern & Layer Mapping:** Decoupled API payloads from the JPA `Customer` entity by introducing `request` and `response` DTOs, and added `mapToEntity` / `mapToResponse` mappers in `CustomerService` across `createCustomer`, `getAllCustomers`, and `getCustomerById`
- **Bean Validation (`spring-boot-starter-validation`):** Added `spring-boot-starter-validation` to Maven, annotated `request` fields with `@NotBlank`, `@Size`, `@Email`, and `@Pattern` (10-digit phone), and enabled payload validation on `POST /api/customer` using `@Valid`
- **Global Exception Handling:** Built `GlobalExceptionHandler` (`@RestControllerAdvice`) with `@ExceptionHandler(MethodArgumentNotValidException.class)` to extract field validation messages and return `400 Bad Request` responses

**Files Added / Updated:**
- [`langGraph/Notebooks/4_prompt.ipynb`](langGraph/Notebooks/4_prompt.ipynb) — `ChatPromptTemplate` and LCEL `prompt | llm` chain demo
- [`langGraph/Notebooks/5_Tools&Binding.ipynb`](langGraph/Notebooks/5_Tools&Binding.ipynb) — Community/custom tools, `llm.bind_tools()`, and `ToolMessage` loop
- [`langGraph/Notebooks/ReAct.ipynb`](langGraph/Notebooks/ReAct.ipynb) — LangGraph ReAct agent with `llm_node`, `tool_node`, and `is_tool_call` routing
- [`java/springboot-demo/pom.xml`](java/springboot-demo/pom.xml) — Added `spring-boot-starter-validation` dependency
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/dto/request/request.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/dto/request/request.java) — Validated customer request DTO (`name`, `email`, `phone`)
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/dto/response/response.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/dto/response/response.java) — Customer response DTO (`id`, `name`, `email`, `phone`)
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/exception/GlobalExceptionHandler.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/exception/GlobalExceptionHandler.java) — `@RestControllerAdvice` validation exception handler returning `400 Bad Request`
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/service/CustomerService.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/service/CustomerService.java) — DTO-to-entity and entity-to-DTO mapping across `CustomerService` methods
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/controller/CustomerController.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/controller/CustomerController.java) — Updated `/api/customer` endpoints to use `@Valid request` and `response` DTOs

### Day 10 — December 14, 2026 (Spring Boot Fund Transfers & Error Responses; LangGraph Parallelization & Conditional Routing)

Upgraded the Spring Boot banking API with DTOs for accounts, structured `ErrorResponse` handling, and atomic `@Transactional` fund transfers — and built parallel fan-out and conditional-routing workflows in LangGraph (alongside a runnable Python module).

**Topics Covered:**
- **Account & Transfer DTOs (Spring Boot):** Renamed customer DTOs to `CustomerRequest`/`CustomerResponse`, standardized entity package naming (`entity.Customer`, `entity.Account`), added `AccountRequest` (with `@NotBlank`, `@Size`, `@DecimalMin`, `@Digits` validation) and `AccountResponse`, and created `TransferRequest` (`fromAccountId`, `toAccountId`, `amount` >= `0.01`)
- **Domain Exceptions & Structured `ErrorResponse`:** Added `CustomerNotFoundException`, `AccountNotFoundException`, and `InsufficientBalanceException`, introduced `ErrorResponse` (`status`, `error`, `messages`), and expanded `GlobalExceptionHandler` (`@RestControllerAdvice`) to handle validation, not-found (`404`), insufficient balance / illegal argument (`400`), and fallback (`500`) errors consistently
- **Transactional Fund Transfer API:** Updated `CustomerService` and `AccountService` to return DTOs and throw domain exceptions, and implemented `@Transactional` `transferMoney(TransferRequest)` (checking distinct accounts, validating balance via `BigDecimal.compareTo`, and debiting/crediting atomically) exposed at `POST /api/accounts/transfer`
- **LangGraph ReAct Streaming (`6_ReAct.ipynb`):** Organized and executed the ReAct agent (`MessagesPlaceholder`, `tool_map`, `ToolMessage`) with live `gemma4:e4b` tool calls (`search`)
- **LangGraph Parallelization (`7_Parallization.ipynb`):** Built a fan-out `StateGraph` (`START` → `create_post_Linkedin`, `create_post_insta`, `create_post_x` → `END`) using a Pydantic `graph_schema` to generate platform-specific posts in parallel
- **LangGraph Conditional Router (`8_Router.ipynb` & `router.py`):** Built a classifier-and-router `StateGraph` using `llm.with_structured_output()` (`llm_schema` / `RouteDecision`) in `decider_node`, conditional routing via `add_conditional_edges`, and extracted an equivalent modular CLI script (`src/langgraph_bootcamp/router.py`)

**Files Added / Updated:**
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/dto/request/CustomerRequest.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/dto/request/CustomerRequest.java) & [`CustomerResponse.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/dto/response/CustomerResponse.java) — Renamed customer request/response DTOs
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/dto/request/AccountRequest.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/dto/request/AccountRequest.java) & [`AccountResponse.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/dto/response/AccountResponse.java) — Validated account DTOs
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/dto/request/TransferRequest.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/dto/request/TransferRequest.java) — Validated fund transfer request DTO
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/dto/response/ErrorResponse.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/dto/response/ErrorResponse.java) — Standard API error payload (`status`, `error`, `messages`)
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/exception/GlobalExceptionHandler.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/exception/GlobalExceptionHandler.java) — Centralized handlers for validation, `CustomerNotFoundException`, `AccountNotFoundException`, `InsufficientBalanceException`, `IllegalArgumentException`, and generic exceptions
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/service/AccountService.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/service/AccountService.java) & [`AccountController.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/controller/AccountController.java) — DTO mapping, domain exceptions, and `@Transactional` `POST /api/accounts/transfer` endpoint
- [`java/springboot-demo/src/main/java/com/example/springboot_demo/service/CustomerService.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/service/CustomerService.java) & [`CustomerController.java`](java/springboot-demo/src/main/java/com/example/springboot_demo/controller/CustomerController.java) — Updated to `CustomerRequest`/`CustomerResponse` and `CustomerNotFoundException`
- [`langGraph/Notebooks/6_ReAct.ipynb`](langGraph/Notebooks/6_ReAct.ipynb) — Updated ReAct notebook (renamed from `ReAct.ipynb`) with live tool-calling stream
- [`langGraph/Notebooks/7_Parallization.ipynb`](langGraph/Notebooks/7_Parallization.ipynb) — Parallel multi-platform post generation `StateGraph`
- [`langGraph/Notebooks/8_Router.ipynb`](langGraph/Notebooks/8_Router.ipynb) — Structured-output classifier and conditional routing `StateGraph`
- [`langGraph/src/langgraph_bootcamp/router.py`](langGraph/src/langgraph_bootcamp/router.py) — Standalone Python module equivalent of `8_Router.ipynb`



