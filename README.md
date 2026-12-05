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
