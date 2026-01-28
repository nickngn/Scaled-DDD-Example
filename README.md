# Hexagonal Architecture with Domain-Driven Design

A comprehensive implementation of **Hexagonal Architecture** (Ports & Adapters) combined with **Domain-Driven Design (DDD)** patterns in a Spring Boot application. This project demonstrates an e-commerce order processing system with inventory management and payment processing capabilities.

## Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Programming Language |
| Spring Boot | 3.5.10 | Application Framework |
| Spring Data JPA | - | Persistence Abstraction |
| H2 Database | - | In-Memory Database |
| MapStruct | 1.5.5 | Object Mapping |
| Lombok | - | Boilerplate Reduction |
| Gradle | - | Build Tool |

---

## Architecture Overview

This project implements a **layered architecture** that combines the principles of **Hexagonal Architecture** and **Domain-Driven Design** to create a highly maintainable, testable, and scalable application.

### Hexagonal Architecture (Ports & Adapters)

The Hexagonal Architecture, also known as Ports and Adapters, isolates the core business logic from external concerns. The application core defines **ports** (interfaces) that external **adapters** implement.

```
                        ┌─────────────────────────────────────┐
                        │           INPUT ADAPTERS            │
                        │  (REST Controllers, Event Listeners)│
                        └─────────────────┬───────────────────┘
                                          │
                                          ▼
┌──────────────────────────────────────────────────────────────────────────────┐
│                                                                              │
│    ┌────────────────────────────────────────────────────────────────────┐   │
│    │                      APPLICATION CORE                               │   │
│    │  ┌─────────────────────────────────────────────────────────────┐   │   │
│    │  │                    USE CASES                                 │   │   │
│    │  │  (PlaceOrderUseCase, CheckInventoryUseCase, ...)            │   │   │
│    │  └─────────────────────────────────────────────────────────────┘   │   │
│    │                              │                                      │   │
│    │                              ▼                                      │   │
│    │  ┌─────────────────────────────────────────────────────────────┐   │   │
│    │  │                    DOMAIN LAYER                              │   │   │
│    │  │  (Aggregates, Entities, Value Objects, Domain Services)     │   │   │
│    │  └─────────────────────────────────────────────────────────────┘   │   │
│    │                              │                                      │   │
│    │                              ▼                                      │   │
│    │  ┌─────────────────────────────────────────────────────────────┐   │   │
│    │  │                   OUTPUT PORTS                               │   │   │
│    │  │  (InventoryPort, PaymentPort, PaymentGateway)               │   │   │
│    │  └─────────────────────────────────────────────────────────────┘   │   │
│    └────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
└────────────────────────────────────────────────────────┬─────────────────────┘
                                                         │
                                                         ▼
                        ┌─────────────────────────────────────┐
                        │          OUTPUT ADAPTERS            │
                        │   (DB Repositories, External APIs)  │
                        └─────────────────────────────────────┘
```

### Domain-Driven Design (DDD)

The project applies DDD tactical patterns to model the business domain effectively:

| Pattern | Description | Examples in Project |
|---------|-------------|---------------------|
| **Aggregate** | Cluster of domain objects treated as a single unit | `Order`, `InventoryItem`, `Payment` |
| **Entity** | Objects with identity | `OrderedItem` |
| **Value Object** | Immutable objects without identity | `ShippingDetails`, `PaymentDetails`, `PickupDetails` |
| **Repository** | Persistence abstraction | `OrderRepository`, `InventoryRepository` |
| **Use Case** | Application services implementing business operations | `PlaceOrderUseCase`, `CheckInventoryUseCase` |
| **Bounded Context** | Explicit boundary around a domain model | `order-module`, `inventory-module`, `payment-module` |

---

## Module Structure

The application is organized into **five Gradle modules**, each with a specific responsibility:

```
hexagonal-architecture-2/
├── application-bootstrap/     # Application entry point & configuration
├── core-module/              # Cross-cutting concerns (Result type)
├── order-module/             # Order bounded context
├── inventory-module/         # Inventory bounded context
├── payment-module/           # Payment bounded context
└── build.gradle              # Root build configuration
```

### Module Dependency Graph

```
                    ┌─────────────────────┐
                    │ application-bootstrap│
                    └──────────┬──────────┘
                               │
           ┌───────────────────┼───────────────────┐
           │                   │                   │
           ▼                   ▼                   ▼
    ┌─────────────┐    ┌─────────────┐    ┌─────────────┐
    │order-module │    │inventory-   │    │payment-     │
    │             │    │module       │    │module       │
    └──────┬──────┘    └──────┬──────┘    └──────┬──────┘
           │                  │                  │
           │  ┌───────────────┤                  │
           │  │               │                  │
           ▼  ▼               ▼                  ▼
    ┌─────────────────────────────────────────────────┐
    │                  core-module                     │
    └─────────────────────────────────────────────────┘
```

**Dependency Rules:**
- `application-bootstrap` depends on all domain modules
- `order-module` depends on `inventory-module`, `payment-module`, and `core-module`
- `inventory-module` and `payment-module` depend only on `core-module`
- `core-module` has no dependencies (pure utilities)

---

## Module Details

### 1. Core Module (`core-module`)

Contains cross-cutting concerns used across all modules.

#### Result Type (Railway-Oriented Programming)

A functional error-handling mechanism inspired by Rust's `Result<T, E>`:

```java
public sealed interface Result<T, E> permits Ok, Err {
    boolean isOk();
    boolean isErr();
    T unwrap();
    T unwrapOr(T defaultValue);
    <U> Result<U, E> map(Function<T, U> mapper);
    <U> Result<U, E> andThen(Function<T, Result<U, E>> mapper);
    Result<T, E> orElse(Function<E, Result<T, E>> mapper);
    <R> R match(Function<T, R> onOk, Function<E, R> onErr);
}
```

**Benefits:**
- Explicit error handling without exceptions
- Composable operations through `map()` and `andThen()`
- Type-safe error propagation

**Usage Example:**
```java
Result<Boolean, String> result = inventoryPort.checkStock(sku, quantity);

return result.match(
    hasStock -> hasStock ? Result.ok(true) : Result.err("Insufficient stock"),
    error -> Result.err("Inventory check failed: " + error)
);
```

---

### 2. Order Module (`order-module`)

The most complex module implementing the **Order** bounded context.

#### Package Structure

```
order-module/
├── domain/           # Domain layer (aggregates, entities, value objects)
├── usecase/          # Use case interfaces and command models
│   └── model/        # Command DTOs
├── app/              # Application services (use case implementations)
│   └── handler/      # Command handlers (strategy pattern)
├── in/               # Input adapters
│   ├── rest/         # REST controllers
│   └── event/        # Event listeners
├── out/              # Output adapters
│   ├── port/         # Output port interfaces
│   ├── adapter/      # Port implementations
│   └── db/           # Database entities and repositories
└── helper/           # Mapping utilities (MapStruct)
```

#### Domain Model

**Order Aggregate:**

```java
public class Order {
    private String id;
    private String customerId;
    private OrderType orderType;
    private OrderStatus status;
    private List<OrderedItem> items;
    private BigDecimal totalAmount;
    private BigDecimal shippingCost;
    private BigDecimal discount;
    private String couponCode;
    private ShippingDetails shippingDetails;
    private PaymentDetails paymentDetails;
    private PickupDetails pickupDetails;
    private SubscriptionDetails subscriptionDetails;
}
```

**Order Types:**
| Type | Description |
|------|-------------|
| `STANDARD` | Regular customer checkout |
| `GUEST` | Checkout without customer account |
| `REORDER` | Quick reorder from previous order |
| `IN_STORE_PICKUP` | Order for store pickup |
| `SUBSCRIPTION` | Recurring subscription order |

**Order Status Flow:**
```
PENDING → CONFIRMED → PROCESSING → SHIPPED → COMPLETED
                   ↘              ↘
                    READY_FOR_PICKUP
                   ↘
                    CANCELLED → REFUNDED
```

#### Command Pattern Implementation

The module uses a **Command Pattern** with **Strategy-based dispatch**:

```
┌─────────────────────────────────────────────────────────────────────────┐
│                        PlaceOrderService                                 │
│                                                                          │
│   ┌─────────────────────────────────────────────────────────────────┐   │
│   │  Handler Registry (Map<Class<?>, PlaceOrderHandler>)            │   │
│   │                                                                  │   │
│   │  CheckoutCommand.class        → CheckoutCommandHandler          │   │
│   │  GuestCheckoutCommand.class   → GuestCheckoutCommandHandler     │   │
│   │  QuickReorderCommand.class    → QuickReorderCommandHandler      │   │
│   │  InStorePickupCommand.class   → InStorePickupOrderCommandHandler│   │
│   │  SubscriptionOrderCommand.class→ SubscriptionOrderCommandHandler│   │
│   └─────────────────────────────────────────────────────────────────┘   │
│                                                                          │
│   placeOrder(PlaceOrderCommand cmd) {                                   │
│       handler = registry.get(cmd.getClass());                           │
│       return handler.handle(cmd);                                       │
│   }                                                                      │
└─────────────────────────────────────────────────────────────────────────┘
```

**Available Commands:**

| Command | Handler | Description |
|---------|---------|-------------|
| `CheckoutCommand` | `CheckoutCommandHandler` | Standard checkout with inventory & payment |
| `GuestCheckoutCommand` | `GuestCheckoutCommandHandler` | Guest checkout (no customer ID) |
| `QuickReorderCommand` | `QuickReorderCommandHandler` | Reorder from previous order |
| `PlaceOrderFromCartCommand` | `PlaceOrderFromCartCommandHandler` | Order from shopping cart |
| `InStorePickupOrderCommand` | `InStorePickupOrderCommandHandler` | In-store pickup order |
| `SubscriptionOrderCommand` | `SubscriptionOrderCommandHandler` | Subscription-based order |

#### Output Ports

**InventoryPort:**
```java
public interface InventoryPort {
    Result<Boolean, String> checkStock(String sku, int quantity);
    Result<Boolean, String> decreaseStock(String sku, int quantity);
}
```

**PaymentPort:**
```java
public interface PaymentPort {
    Result<Boolean, String> processPayment(String orderId, BigDecimal amount, String paymentMethod);
}
```

---

### 3. Inventory Module (`inventory-module`)

Manages product inventory and stock levels.

#### Package Structure

```
inventory-module/
├── domain/           # InventoryItem aggregate, StockStatus enum
├── usecase/          # Use case interfaces
│   └── model/        # Command models
├── app/              # InventoryService implementation
├── in/rest/          # REST controller
└── out/db/           # Repository and entity
```

#### Domain Model

```java
public class InventoryItem {
    private String id;
    private String sku;
    private String productName;
    private int totalQuantity;
    private int reservedQuantity;
    private StockStatus status;

    public int getAvailableQuantity() {
        return totalQuantity - reservedQuantity;
    }

    public void increaseStock(int amount) { ... }
    public void decreaseStock(int amount) { ... }
}
```

#### Use Cases

| Use Case | Operations |
|----------|------------|
| `CheckInventoryUseCase` | `getInventory(sku)`, `hasStock(sku, quantity)` |
| `AdjustInventoryUseCase` | `adjustStock(AdjustStockCommand)` |

---

### 4. Payment Module (`payment-module`)

Handles payment processing through external gateways.

#### Package Structure

```
payment-module/
├── domain/           # Payment aggregate, PaymentStatus enum
├── usecase/          # ProcessPaymentUseCase
│   └── model/        # ProcessPaymentCommand
├── app/              # PaymentService
├── in/rest/          # REST controller
└── out/
    ├── db/           # Repository and entity
    └── gateway/      # PaymentGateway port and MockPaymentGateway adapter
```

#### Gateway Abstraction

```java
// Port (interface)
public interface PaymentGateway {
    Result<Boolean, String> charge(BigDecimal amount, String paymentMethod, String description);
}

// Adapter (implementation)
@Component
public class MockPaymentGateway implements PaymentGateway {
    @Override
    public Result<Boolean, String> charge(BigDecimal amount, String paymentMethod, String description) {
        if (amount.compareTo(BigDecimal.valueOf(10000)) > 0) {
            return Result.err("Payment amount exceeds limit");
        }
        return Result.ok(true);
    }
}
```

This abstraction allows easy replacement of the mock gateway with a real payment provider (Stripe, PayPal, etc.) without changing business logic.

---

### 5. Application Bootstrap (`application-bootstrap`)

The entry point that assembles all modules and provides configuration.

```java
@SpringBootApplication
public class HexagonalArchitecture2Application {
    public static void main(String[] args) {
        SpringApplication.run(HexagonalArchitecture2Application.class, args);
    }
}
```

**Configuration (`application.yaml`):**
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:hexadb
    driver-class-name: org.h2.Driver
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true
  h2:
    console:
      enabled: true
      path: /h2-console
```

---

## Data Flow Example

### Checkout Order Flow

```
1. HTTP POST /place-order
   │
   ▼
2. PlaceOrderRestController.placeOrder(CheckoutCommand)
   │
   ▼
3. PlaceOrderService.placeOrder(command)
   │ (dispatches to handler based on command type)
   ▼
4. CheckoutCommandHandler.handle(CheckoutCommand)
   │
   ├──► OrderMapper.toOrder(command)
   │    (creates Order domain object)
   │
   ├──► For each OrderedItem:
   │    │
   │    ├──► InventoryPort.checkStock(sku, quantity)
   │    │    └──► InventoryAdapter
   │    │         └──► CheckInventoryUseCase.hasStock()
   │    │              └──► InventoryService
   │    │                   └──► InventoryRepository.findBySku()
   │    │
   │    └──► InventoryPort.decreaseStock(sku, quantity)
   │         └──► InventoryAdapter
   │              └──► AdjustInventoryUseCase.adjustStock()
   │                   └──► InventoryService
   │                        └──► InventoryRepository.save()
   │
   ├──► OrderRepository.save(order)  [status: PENDING]
   │
   ├──► PaymentPort.processPayment(orderId, amount, method)
   │    └──► PaymentAdapter
   │         └──► ProcessPaymentUseCase.processPayment()
   │              └──► PaymentService
   │                   ├──► PaymentGateway.charge()
   │                   │    └──► MockPaymentGateway
   │                   └──► PaymentRepository.save()
   │
   └──► OrderRepository.save(order)  [status: CONFIRMED]
        │
        ▼
5. Result<Boolean, String> returned
   │
   ▼
6. HTTP Response 200 OK
```

---

## Design Patterns Used

### 1. Hexagonal Architecture (Ports & Adapters)

**Ports:**
- `InventoryPort` - interface for inventory operations
- `PaymentPort` - interface for payment operations
- `PaymentGateway` - interface for external payment services

**Adapters:**
- `InventoryAdapter` - implements `InventoryPort`, delegates to inventory use cases
- `PaymentAdapter` - implements `PaymentPort`, delegates to payment use cases
- `MockPaymentGateway` - implements `PaymentGateway` for testing

### 2. Strategy Pattern

Different order types are handled by different strategies (handlers):

```java
public interface PlaceOrderHandler {
    Class<? extends PlaceOrderCommand> supportedCommand();
    Result<Boolean, String> handle(PlaceOrderCommand command);
}
```

### 3. Command Pattern

Operations are encapsulated as command objects:

```java
public abstract class PlaceOrderCommand {
    // Base command
}

public class CheckoutCommand extends PlaceOrderCommand {
    private String customerId;
    private List<OrderedItemCommand> items;
    private ShippingInfo shippingInfo;
    private PaymentInfo paymentInfo;
}
```

### 4. Repository Pattern

Database access is abstracted through repository interfaces:

```java
public interface OrderRepository extends JpaRepository<OrderEntity, String> {
}

public interface InventoryRepository extends JpaRepository<InventoryEntity, String> {
    Optional<InventoryEntity> findBySku(String sku);
}
```

### 5. Adapter/Wrapper Pattern

External systems are wrapped to conform to internal interfaces:

```java
@Component
@RequiredArgsConstructor
public class PaymentAdapter implements PaymentPort {
    private final ProcessPaymentUseCase processPaymentUseCase;

    @Override
    public Result<Boolean, String> processPayment(String orderId, BigDecimal amount, String paymentMethod) {
        return processPaymentUseCase.processPayment(
            new ProcessPaymentCommand(orderId, amount, paymentMethod)
        ).map(payment -> true);
    }
}
```

### 6. Result Pattern (Railway-Oriented Programming)

Functional error handling without exceptions:

```java
public Result<Boolean, String> placeOrder(PlaceOrderCommand command) {
    return handler.handle(command)
        .andThen(this::validateOrder)
        .andThen(this::processPayment)
        .map(order -> true);
}
```

---

## API Endpoints

### Order Module

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/place-order` | Place a new order |

**Request Body (CheckoutCommand):**
```json
{
  "customerId": "customer-123",
  "items": [
    {
      "sku": "PROD-001",
      "quantity": 2,
      "price": 29.99
    }
  ],
  "shippingInfo": {
    "address": "123 Main St",
    "city": "New York",
    "zipCode": "10001"
  },
  "paymentInfo": {
    "method": "CREDIT_CARD"
  }
}
```

### Inventory Module

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/inventory/{sku}` | Get inventory by SKU |
| POST | `/inventory/adjust` | Adjust stock levels |

### Payment Module

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/payments` | Process a payment |

---

## Getting Started

### Prerequisites

- Java 21 or higher
- Gradle 8.x

### Build

```bash
./gradlew build
```

### Run

```bash
./gradlew :application-bootstrap:bootRun
```

### Access H2 Console

Navigate to `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:hexadb`
- Username: `sa`
- Password: (empty)

---

## Testing Strategy

The hexagonal architecture enables multiple testing approaches:

### 1. Unit Tests (Domain Layer)
Test domain logic in isolation without any infrastructure:

```java
@Test
void shouldCalculateAvailableQuantity() {
    InventoryItem item = new InventoryItem("1", "SKU-001", "Product", 100, 20, StockStatus.IN_STOCK);
    assertEquals(80, item.getAvailableQuantity());
}
```

### 2. Integration Tests (Use Cases)
Test use cases with mocked ports:

```java
@Test
void shouldPlaceOrderWhenStockAvailable() {
    when(inventoryPort.checkStock("SKU-001", 2)).thenReturn(Result.ok(true));
    when(inventoryPort.decreaseStock("SKU-001", 2)).thenReturn(Result.ok(true));
    when(paymentPort.processPayment(any(), any(), any())).thenReturn(Result.ok(true));

    Result<Boolean, String> result = handler.handle(command);

    assertTrue(result.isOk());
}
```

### 3. End-to-End Tests (Full Stack)
Test complete flows through REST controllers:

```java
@SpringBootTest
@AutoConfigureMockMvc
class OrderE2ETest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCompleteCheckout() throws Exception {
        mockMvc.perform(post("/place-order")
                .contentType(MediaType.APPLICATION_JSON)
                .content(checkoutJson))
            .andExpect(status().isOk());
    }
}
```

---

## Extending the System

### Adding a New Order Type

1. **Create a new command** in `order-module/usecase/model/`:
```java
public class ExpressCheckoutCommand extends PlaceOrderCommand {
    private String expressDeliverySlot;
    // ...
}
```

2. **Create a handler** in `order-module/app/handler/`:
```java
@Component
@RequiredArgsConstructor
public class ExpressCheckoutCommandHandler implements PlaceOrderHandler {
    @Override
    public Class<? extends PlaceOrderCommand> supportedCommand() {
        return ExpressCheckoutCommand.class;
    }

    @Override
    public Result<Boolean, String> handle(PlaceOrderCommand command) {
        // Implementation
    }
}
```

3. The handler is **automatically registered** via Spring's dependency injection.

### Adding a New Payment Gateway

1. **Implement the PaymentGateway port**:
```java
@Component
@Profile("production")
public class StripePaymentGateway implements PaymentGateway {
    @Override
    public Result<Boolean, String> charge(BigDecimal amount, String paymentMethod, String description) {
        // Stripe API integration
    }
}
```

2. **Configure the profile** in application.yaml or via environment variables.

### Adding a New Module

1. Create a new Gradle subproject
2. Add dependency to `core-module` for the `Result` type
3. Define domain models, use cases, and adapters
4. Add the module dependency to `application-bootstrap`

---

## Best Practices Demonstrated

1. **Dependency Rule**: Dependencies point inward; domain has no external dependencies
2. **Ports as Contracts**: Interfaces define boundaries between layers
3. **Adapters as Implementations**: Concrete implementations handle infrastructure concerns
4. **Rich Domain Models**: Business logic lives in domain objects, not services
5. **Use Cases as Application Services**: Orchestrate domain operations
6. **Command Pattern**: Encapsulate operations as objects for flexibility
7. **Result Type**: Explicit error handling without exceptions
8. **Module Boundaries**: Clear separation through Gradle modules

---

## References

- [Hexagonal Architecture (Alistair Cockburn)](https://alistair.cockburn.us/hexagonal-architecture/)
- [Domain-Driven Design (Eric Evans)](https://domainlanguage.com/ddd/)
- [Clean Architecture (Robert C. Martin)](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [Railway-Oriented Programming](https://fsharpforfunandprofit.com/rop/)
