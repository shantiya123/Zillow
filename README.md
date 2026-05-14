A command-line real estate marketplace built with Java using Object-Oriented Programming principles.

This project simulates a simplified version of Zillow or Divar where users can:
- Create accounts
- List houses
- Buy properties
- Rent properties
- Create advertisements
- Manage contracts
- Track owned/rented houses

This project started as a university OOP assignment but evolved into a larger system design exercise where I focused on building cleaner architecture and stronger object relationships.

---

## Features

### User Management
- User signup
- Login system
- Profile management

### Property Management
Users can:
- Add new houses
- View all listed houses
- Manage owned properties
- Track rented properties

#### Supported Property Types
- Apartment
- Villa
- Penthouse

### Advertisement System
Users can:
- Create advertisements
- Manage their advertisements
- View available listings

### Contract System
The platform supports:
- Buying contracts
- Renting contracts
- Contract tracking

---

## Architecture

This project follows an MVC-inspired architecture:

text
src/
├── Controller/
├── Models/
│   ├── House/
│   ├── Contracts/
│   └── Users.java
└── views/


### Models Layer
Responsible for business logic and system entities.

House Model
Built using inheritance to demonstrate OOP principles:
- Inheritance: Apartment, Villa, and Penthouse inherit from the base House class.
- Polymorphism & Abstraction: Specialized behaviors for different property types.

### Controller Layer
Responsible for application flow and routing logic (e.g., Router.java, controller.java).

### View Layer
Responsible for CLI interaction, including menus, user input, and navigation.

---

## OOP Concepts Used

- Inheritance: Shared attributes across house types.
- Encapsulation: Protecting data within objects.
- Abstraction: Defining high-level property interfaces.
- Polymorphism: Handling different property types through a single reference.

---

## Challenges Solved

- Managing object relationships: Coordinating how a user interacts with houses, advertisements, and contracts.
- Maintainable CLI architecture: Decoupling business logic from the user interface to ensure scalability.
- Data persistence: Implementing logic for managing application state and data.

---

## Technologies Used

- Java
- Object-Oriented Programming
- CLI Architecture
- MVC Design Pattern

---

## How to Run

1. Clone the repository:
  
bash
   git clone https://github.com/[YOUR_USERNAME]/[YOUR_REPO_NAME].git
   
   *(Note: Replace the placeholder with your actual repository link)*

2. Open the project in your preferred IDE (IntelliJ IDEA, Eclipse, or VS Code).

3. Run the application:
   Execute Main.java to start the CLI.

---

## What I Learned

This project helped me bridge the gap between knowing Java syntax and designing complex systems. It improved my understanding of object modeling, architecture design, and code organization.

---

## Future Improvements

- Database integration (SQL)
- Enhanced authentication
- REST API implementation
- Unit testing for core logic
- Improved error handling and input validation