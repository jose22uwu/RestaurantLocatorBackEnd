---
name: databaseconventions
description: Enforces snake_case and full words for all database names; no abbreviations. Use when creating or modifying database schemas, tables, columns, migrations, or ORM mappings to ensure consistent database naming.
---

# Database Conventions (snake_case, Full Words)

## Core Rules

1. **Use snake_case** for all database identifiers.
2. **Use full words only**; never abbreviations.

This applies to:
- Table names
- Column names
- Index names
- Constraint names
- Sequence names
- Any identifier in SQL or migration scripts

## Naming Standards

### Table Names
- snake_case, full words, typically plural.
- Examples:
  - `user_profiles`
  - `order_items`
  - `payment_transactions`
- Avoid: `usr_prof`, `ord_itm`, `pay_txn`

### Column Names
- snake_case, full words.
- Examples:
  - `first_name`
  - `email_address`
  - `created_at`
  - `is_active`
- Avoid: `fname`, `email_addr`, `crt_at`, `active` (if `is_active` is intended)

### Foreign Keys
- Pattern: `{referenced_table_singular}_id` or `{referenced_table}_id` per project.
- Examples:
  - `user_id` (references `users`)
  - `order_id` (references `orders`)

## When to Apply

Apply when:
- Creating or altering tables
- Adding or renaming columns
- Writing migrations
- Defining ORM entities that map to the database
- Writing raw SQL or queries

## Language

- Keep database names in **English** (see databaseenglishnames skill if applicable).

## Examples

### Correct

```sql
CREATE TABLE user_profiles (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    email_address VARCHAR(255),
    phone_number VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);
```

### Incorrect

```sql
-- Abbreviations and wrong case
CREATE TABLE usr_prof (
    id BIGINT,
    uid BIGINT,
    fname VARCHAR(100),
    lname VARCHAR(100),
    email_addr VARCHAR(255),
    ph_num VARCHAR(20),
    crt_at TIMESTAMP,
    act BOOLEAN
);
```

## Integration

This skill aligns with:
- **databaseenglishnames**: English names for tables and columns.
- **codeconventions**: Application code uses CamelCase; database layer uses snake_case as defined here.
