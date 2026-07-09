# Database Documentation

Database: PostgreSQL

Provider: Supabase

Migration Tool: Flyway

Versioning Strategy: Forward Only Migration

---

## Main Tables

users

categories

products

tables

orders

order_items

payments

suppliers

inventory_items

inventory_transactions

---

## Global Columns

id UUID

created_at TIMESTAMPTZ

created_by VARCHAR

updated_at TIMESTAMPTZ

updated_by VARCHAR

deleted_at TIMESTAMPTZ

deleted_by VARCHAR

is_deleted BOOLEAN

version INTEGER

---

## Rules

Soft Delete Mandatory

Optimistic Locking Mandatory

No Physical Delete

No Hibernate DDL Generation

Flyway = Single Source of Truth
