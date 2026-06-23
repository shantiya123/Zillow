# Zillow CLI 🏠 — Real Estate Marketplace in Java

A command-line real estate platform built in Java — supporting property listings, buy/rent contracts, user accounts, and advertisements. The project started as a university OOP assignment and evolved into an exercise in framework-level architecture: the routing system, view abstraction, and persistence layer were all built from scratch without external libraries.

---

## Engineering Decisions

### Reflection-Based Router
The core of the project is a custom URL router built with Java Reflection. String paths map to view classes in a `HashMap<String, Class<? extends base>>`. When a command is entered, the router resolves the class at runtime and instantiates it using `getDeclaredConstructor().newInstance()` — no switch statements, no if-else chains:

```java
public static Map<String, Class<? extends base>> urlPatterns = new HashMap<>();

// Registration
Register("start/login", Loginview.class);
Register("start/AddHouse", addAnewHouse.class);
Register("start/profile", Profile.class);
// ...

// Resolution via Reflection
Class<? extends base> controllerClass = urlPatterns.get(path);
base cbv = controllerClass.getDeclaredConstructor().newInstance();
```

This is the same pattern Django uses internally to resolve URL patterns to view classes. Building it manually in Java made the framework lifecycle concrete — not just something that happens behind a framework.

### Abstract Class-Based Views
All views extend an abstract `base` class that handles shared behavior: input/output, command parsing, password hashing (SHA-256), navigation history, and redirects. Individual views only implement their specific logic — the same separation Django's `View` base class enforces:

```java
public abstract class base {
    public static void Redirect(String path) { ... }
    public void RedirectbyCommand(String command) { ... }
    public static String hashpassword(String password) { ... }
    // shared CLI I/O, navigation, command registry
}
```

### Abstract Pricing with Polymorphism
The `house` abstract class defines `CalculatePrice()` as an abstract method. Each property type (Apartment, Villa, Penthouse) implements its own pricing logic based on area coefficients, floor count, and property-specific multipliers. A single reference to `house` handles all types — the caller never needs to know the concrete class.

```java
public abstract class house extends models {
    public abstract void CalculatePrice();
    public abstract String getDetails();
    // shared: area, bedrooms, bathrooms, owner, tenant, situation
}
```

### Hand-Rolled Persistence Layer
Without a database or ORM, all models implement a `save()`, `delete()`, and `update()` pattern through a shared `models` base class using Java serialization. This is a simplified ORM — every entity knows how to persist itself, load all records, and clean up after itself:

```java
@Override
public void save() {
    ArrayList<house> houses = loadAll(getDbfile());
    houses.add(this);
    saveAll(houses, getDbfile());
}
```

### Contract System with State Management
The `Contract` class manages the full lifecycle of buy and rent transactions — balance checks, ownership transfer, situation state changes, and contract deactivation on failure. Business logic lives in the model, not scattered across views.

---

## Architecture

```
src/
├── Controller/
│   ├── Router.java        ← Reflection-based URL dispatcher
│   ├── controller.java    ← Navigation history + path management
│   └── PasswordHash.java
├── Models/
│   ├── House/
│   │   ├── house.java     ← Abstract base with pricing + persistence
│   │   ├── Apartment.java
│   │   ├── Villa.java
│   │   └── Penthouse.java
│   ├── contracts/
│   │   └── Contract.java  ← Buy/rent lifecycle management
│   ├── Users.java
│   └── models.java        ← Abstract persistence base (save/delete/update)
├── views/
│   ├── base.java          ← Abstract CBV with shared CLI behavior
│   ├── Home.java
│   ├── Loginview.java
│   ├── addAnewHouse.java
│   └── myViews/           ← User-specific views (profile, contracts, listings)
└── Main.java
```

---

## Features

- User registration and login with SHA-256 password hashing
- Property listings: Apartment, Villa, Penthouse
- Buy and rent contracts with balance validation and ownership transfer
- Immediate sale mode (10% discount, transfers to marketplace)
- Area-based pricing with floor and zone coefficients
- Navigation history and command-based routing (`/h` home, `/b` back, `/e` exit)
- Animated CLI output with per-character typing effect

---

## OOP Concepts Applied

| Concept | Where |
|---------|-------|
| Abstraction | `house` and `base` abstract classes |
| Inheritance | Apartment, Villa, Penthouse extend `house` |
| Polymorphism | `CalculatePrice()` and `getDetails()` per property type |
| Encapsulation | Private fields with controlled access across all models |
| Reflection | Router resolves and instantiates view classes at runtime |

---

## How to Run

**Requirements:** Java 11+

```bash
git clone https://hamgit.ir/shantiyapou/zillow.git
cd zillow
javac -d out src/**/*.java src/*.java
java -cp out Main
```

Or open in IntelliJ IDEA and run `Main.java` directly.

---

## What I Learned

Building the router with Reflection made Django's internal URL resolution concrete — I understood what was actually happening behind `urls.py` and `as_view()`. Designing the `house` hierarchy forced real decisions about what belongs in the abstract base versus the subclass. The persistence layer showed exactly why ORMs exist.

---

## What's Next

- Replace file serialization with SQLite via JDBC
- REST API layer using Spring Boot
- Unit tests with JUnit 5

---

## Author

**Shantia Shirvani**
Student at Sharif University of Technology — Backend Developer

[hamgit.ir/shantiyapou](https://hamgit.ir/shantiyapou) · shantiyapou@gmail.com
