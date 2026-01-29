---
name: codeconventions
description: Enforces CamelCase for all code in the project. Use when writing or editing application code, naming variables, classes, methods, or identifiers to ensure consistent CamelCase naming.
---

# Code Conventions (CamelCase)

## Core Rule

**All code in the project MUST use CamelCase for naming.**

This applies to:
- Class names
- Method and function names
- Variable names (local, parameters, properties)
- Type and interface names
- Enum members (when project uses PascalCase for enums)
- Any identifier in application code

## Naming Standards

### Classes, Types, Interfaces
- Use PascalCase (first letter of each word capitalized).
- Examples:
  - `UserProfile`
  - `OrderItem`
  - `PaymentService`

### Methods and Functions
- Use camelCase (first word lowercase, subsequent words capitalized).
- Examples:
  - `getUserById`
  - `calculateTotalPrice`
  - `saveOrder`

### Variables and Parameters
- Use camelCase.
- Examples:
  - `userId`
  - `totalAmount`
  - `isActive`

## When to Apply

Apply when:
- Writing new application code
- Naming new classes, methods, or variables
- Refactoring or renaming identifiers
- Reviewing code for convention compliance

## Out of Scope

- **Database schema**: Use snake_case and full words (see databaseconventions skill).
- **Configuration keys**: Follow project config convention if different.
- **File names**: Follow framework or project convention (e.g. kebab-case for components).

## Examples

```java
// Correct
public class UserProfile {
    private String firstName;
    private String lastName;

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
```

```java
// Incorrect
public class user_profile {
    private String first_name;
    public String get_full_name() { ... }
}
```
