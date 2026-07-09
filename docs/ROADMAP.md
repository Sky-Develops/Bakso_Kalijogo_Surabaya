# ROADMAP.md
# Rewrite POS Bakso Kalijogo
# Version 2.0
# Last Updated: 2026-07-09

---

# PROJECT STATUS

Current Progress:

✅ Step 1 - Architecture Planning
✅ Step 2 - Software Design
✅ Step 3 - Environment Planning
✅ Step 4 - Logging Strategy
✅ Step 5 - Exception Strategy
✅ Step 6 - API Design
✅ Step 7 - Database Design
✅ Step 8 - Final SDD Review

✅ Step 9 - Project Bootstrap
✅ Step 10 - Flyway Foundation
✅ Step 10.5 - Database Optimization
✅ Step 11 - Entity Layer
✅ Step 12 - Repository Layer
✅ Step 13 - DTO + MapStruct
✅ Step 14 - Exception Handling + Validation + Response Standardization

Current Branch State:

Backend Foundation Complete

---

# NEW ROADMAP

Only 5 Mega Steps Remaining

---

# MEGA STEP A

## SECURITY + AUTHENTICATION + USER MANAGEMENT

Status:
PENDING

Goal:
Backend login system fully operational

Tasks:

### OAuth2

- Google Login
- OAuth2 Success Handler
- OAuth2 Failure Handler

### JWT

- JWT Provider
- JWT Filter
- JWT Utility
- Access Token
- Refresh Token

### Security

- SecurityConfig
- AuthenticationEntryPoint
- AccessDeniedHandler

### User

- Current User Endpoint
- User Profile Endpoint
- User Role Management

### Audit

- AuditorAware Implementation

### API

POST /api/v1/auth/google

POST /api/v1/auth/refresh

POST /api/v1/auth/logout

GET /api/v1/users/me

Output:

Login works

JWT works

Refresh Token works

Role Based Access works

Commit:

feat(auth): complete oauth2 and jwt security implementation

---

# MEGA STEP B

## COMPLETE BUSINESS API

Status:
PENDING

Goal:
Backend 100% Complete

Modules:

### Category

CRUD

### Product

CRUD

Upload Image

Search

Pagination

### Table

CRUD

QR Token

### Order

Create Order

Update Order

Cancel Order

Order History

### Order Item

CRUD

### Payment

CRUD

Payment Flow

### Supplier

CRUD

### Inventory Item

CRUD

### Inventory Transaction

Stock In

Stock Out

Adjustment

### Dashboard

Statistics

Revenue

Orders

Best Seller

Low Stock

Requirements:

Pagination

Sorting

Filtering

Search

Specification

Soft Delete

Audit

Validation

Response Standardization

Output:

/api/v1/categories

/api/v1/products

/api/v1/tables

/api/v1/orders

/api/v1/payments

/api/v1/inventory

/api/v1/dashboard

Commit:

feat(api): complete business modules implementation

---

# MEGA STEP C

## FRONTEND IMPLEMENTATION

Status:
PENDING

IMPORTANT:

Always use:

desain figma/

as single source of truth for UI design.

Every page must match Figma.

No design improvisation without approval.

Stack:

Next.js 15

TypeScript

Tailwind CSS

Shadcn UI

TanStack Query

Axios

Zustand

Target Pages:

### Public

Landing

Login

### Admin

Dashboard

POS

Orders

Products

Categories

Inventory

Inventory Transactions

Suppliers

Tables

Profile

Settings

Requirements:

Responsive

Mobile First

Tablet Ready

Desktop Ready

Reusable Components

Feature Based Structure

Output:

Frontend runnable

All pages completed

Design follows Figma

Commit:

feat(frontend): implement complete ui based on figma design

---

# MEGA STEP D

## INTEGRATION + DEMO READY

Status:
PENDING

Goal:
Ready for Client Demo

Integration:

Frontend

Backend

Supabase

OAuth2

JWT

Features:

Login Flow

Protected Routes

CRUD Operations

Dashboard

POS Transaction

Order Flow

Payment Flow

Inventory Flow

UI States:

Loading State

Error State

Empty State

Skeleton

Toast

Confirmation Dialog

Output:

Demo Ready

Commit:

feat(integration): complete frontend backend integration

---

# MEGA STEP E

## DEPLOYMENT + PRODUCTION

Status:
PENDING

Goal:
Production Ready

Backend:

Docker

Docker Compose

Ubuntu Server

Nginx

SSL

Frontend:

Vercel

or

Ubuntu VPS

Database:

Supabase

Deliverables:

docker-compose.yml

nginx.conf

.env.example

README.md

DEPLOYMENT.md

Backup Strategy

Restore Strategy

Monitoring Setup

Health Check Setup

Output:

Production Ready

Commit:

chore(deploy): production deployment setup

---

# PROJECT RULES

Always read:

docs/PRD.md

docs/SDD.md

docs/DATABASE.md

docs/API_CONTRACT.md

docs/FRONTEND_DESIGN.md

docs/ARCHITECTURE.md

docs/ROADMAP.md

before coding.

ROADMAP.md is the latest source of project progress.

Never regenerate completed layers.

Never modify architecture without approval.

Always continue from latest completed Mega Step.

Current Target:

MEGA STEP A

SECURITY + AUTHENTICATION + USER MANAGEMENT

Next After Completion:

MEGA STEP B

COMPLETE BUSINESS API