---
name: databaseenglishnames
description: Enforces English naming convention for all database tables and attributes. Use when creating or modifying database schemas, writing SQL queries, or defining database models to ensure all table names and column attributes are in English.
---

# Database English Naming Convention

## Core Rule

**All database table names and attribute/column names MUST be in English.**

This applies to:
- Table names
- Column/attribute names
- Foreign key columns
- Index names
- Constraint names

## Naming Standards

### Table Names
- Use English nouns in plural form (e.g., `users`, `orders`, `products`)
- Use `snake_case` convention with full words, never abbreviations
- Examples:
  - ✅ `user_profiles`
  - ✅ `order_items`
  - ❌ `usuarios` (Spanish)
  - ❌ `perfiles_usuarios` (Spanish)
  - ❌ `usr_prof` (abbreviation)

### Column/Attribute Names
- Use English descriptive names
- Use `snake_case` convention with full words, never abbreviations
- Examples:
  - ✅ `first_name`
  - ✅ `email_address`
  - ✅ `created_at`
  - ✅ `is_active`
  - ❌ `nombre` (Spanish)
  - ❌ `correo_electronico` (Spanish)
  - ❌ `fecha_creacion` (Spanish)
  - ❌ `activo` (Spanish)

### Foreign Keys
- Follow pattern: `{referenced_table}_id`
- Examples:
  - ✅ `user_id` (references `users` table)
  - ✅ `order_id` (references `orders` table)
  - ❌ `id_usuario` (Spanish)
  - ❌ `id_pedido` (Spanish)

## When to Apply

Apply this rule when:
- Creating new database schemas
- Adding new tables or columns
- Writing migration scripts
- Defining ORM models
- Writing SQL queries
- Reviewing database designs

## Integration with Database Conventions

This rule complements the existing database convention rule (`.cursor/rules/databaseconventions.mdc`) which specifies:
- `snake_case` convention
- Full words, never abbreviations

Together, these rules ensure: **English names + snake_case + full words = consistent, maintainable database schema**

## Examples

### Correct Schema
```sql
CREATE TABLE user_profiles (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    email_address VARCHAR(255) UNIQUE,
    phone_number VARCHAR(20),
    date_of_birth DATE,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);
```

### Incorrect Schema (Spanish names)
```sql
-- ❌ DO NOT USE
CREATE TABLE perfiles_usuarios (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    id_usuario BIGINT NOT NULL,
    nombre VARCHAR(100),
    apellido VARCHAR(100),
    correo_electronico VARCHAR(255),
    telefono VARCHAR(20),
    fecha_nacimiento DATE,
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Enforcement

When reviewing or creating database code:
1. Verify all table names are in English
2. Verify all column names are in English
3. Verify all foreign key names follow English convention
4. Reject any Spanish or other non-English names
5. Suggest English alternatives if non-English names are found

---

# Overview

This skill ensures database schemas maintain consistency by requiring all table and attribute names to be in English, following snake_case convention with full words.
