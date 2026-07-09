# Product Requirements Document (PRD)

# Bakso Kalijogo Surabaya
Enterprise Restaurant POS System

Version: 1.0
Status: Approved
Last Updated: 09 July 2026

---

# 1. Product Overview

Bakso Kalijogo Surabaya adalah sistem POS (Point of Sale) berbasis Web yang digunakan untuk mengelola operasional restoran secara terintegrasi.

Project ini merupakan penulisan ulang (rewrite) dari aplikasi sebelumnya yang dibangun menggunakan Next.js menjadi Enterprise Application menggunakan Java Spring Boot.

Sistem akan digunakan oleh:

- Admin
- Kasir
- Customer

dalam satu ekosistem yang terintegrasi.

---

# 2. Product Vision

Membangun sistem POS restoran modern yang:

- Cepat
- Stabil
- Aman
- Mudah digunakan
- Mudah dikembangkan
- Mendukung pertumbuhan bisnis restoran

---

# 3. Business Goals

Tujuan utama sistem:

- Mempercepat proses transaksi
- Mengurangi kesalahan pencatatan pesanan
- Mempermudah pemesanan pelanggan melalui QR Meja
- Mempermudah pengelolaan menu
- Mempermudah pengelolaan inventori
- Menyediakan laporan penjualan yang akurat
- Menyediakan dashboard operasional restoran secara realtime

---

# 4. User Roles

## ADMIN

Memiliki akses penuh terhadap sistem.

Hak akses:

- Dashboard
- User Management
- Category Management
- Product Management
- Table Management
- Order Management
- Payment Management
- Inventory Management
- Supplier Management
- Reports
- Settings

---

## CASHIER

Hak akses:

- Dashboard Kasir
- POS
- Order Management
- Payment
- Table Monitoring

Tidak dapat:

- Mengelola User
- Mengubah konfigurasi sistem

---

## CUSTOMER

Hak akses:

- Login Google
- Scan QR Meja
- Melihat Menu
- Menambahkan ke Cart
- Checkout
- Melihat Status Order
- Melihat Riwayat Pesanan

---

# 5. Platform

## Admin Dashboard

Target:

Desktop First

Minimal Resolution:

1366x768

---

## Cashier POS

Target:

Desktop First

Touch Friendly

Minimal Resolution:

1366x768

---

## Customer Ordering

Target:

Mobile First

Minimal Resolution:

360x800

Responsive

---

# 6. UI Source of Truth

Seluruh implementasi UI wajib mengikuti desain Figma.

Desain Figma adalah sumber kebenaran utama (Source of Truth).

AI tidak boleh:

- Mengubah layout
- Mengubah warna
- Mengubah spacing
- Mengubah typography
- Mengubah navigasi
- Mengubah struktur halaman

tanpa persetujuan Developer.

Jika terjadi konflik:

Figma Design menang.

---

# 7. Technology Stack

## Backend

- Java 21
- Spring Boot 3.3.x

## Database

- PostgreSQL
- Supabase

## Migration

- Flyway

## Security

- Spring Security
- Google OAuth2
- JWT

## Documentation

- Swagger OpenAPI

## Object Mapping

- MapStruct

## QR Generator

- ZXing

## Build Tool

- Maven

---

# 8. Architecture

Architecture Style:

Clean Architecture

Layer:

Controller
↓
Service
↓
Repository
↓
Database

Tidak diperbolehkan:

Controller → Repository

secara langsung.

---

# 9. Database Rules

Database menggunakan PostgreSQL.

Flyway menjadi:

Single Source of Truth.

Hibernate tidak diperbolehkan membuat schema.

Konfigurasi:

spring.jpa.hibernate.ddl-auto=validate

---

# 10. Core Modules

## Authentication

Fitur:

- Google OAuth2 Login
- JWT Authentication
- Logout

---

## Dashboard

Menampilkan:

- Total Order
- Total Revenue
- Total Product
- Total Customer
- Top Selling Product
- Inventory Alert

---

## Category

CRUD Category

---

## Product

CRUD Product

Field utama:

- Name
- SKU
- Price
- Description
- Image
- Availability
- Best Seller

---

## Restaurant Table

CRUD Table

QR Table Generation

Table Status:

- Available
- Occupied
- Reserved

---

## Customer Menu

Fitur:

- Browse Menu
- Search Menu
- Filter Category

---

## Cart

Fitur:

- Add Item
- Update Quantity
- Remove Item

---

## Order

Fitur:

- Create Order
- Order Status
- Order History

Status:

- Pending
- Processing
- Completed
- Cancelled

---

## Payment

Metode:

- Cash
- QRIS
- Transfer
- E-Wallet

---

## Supplier

CRUD Supplier

---

## Inventory

Fitur:

- Inventory Item
- Inventory Transaction
- Stock Monitoring

---

## Reports

Laporan:

- Daily
- Weekly
- Monthly

Export:

- PDF
- Excel

---

## Settings

Pengaturan sistem:

- Profile
- Restaurant Information
- Application Configuration

---

# 11. Non Functional Requirements

Response Time:

< 2 Detik

Dashboard:

< 3 Detik

Availability:

99%

---

# 12. Security Requirements

Wajib menggunakan:

- Google OAuth2
- JWT
- Role Based Access Control
- Soft Delete
- Audit Trail
- Optimistic Locking
- Global Exception Handler
- Validation Layer

Tidak boleh:

- Hardcoded Secret
- Hardcoded Credential

---

# 13. Development Rules

Entity tidak boleh diekspos langsung.

Gunakan DTO.

Gunakan MapStruct.

Gunakan API Versioning.

Format endpoint:

/api/v1

Response menggunakan JSON.

---

# 14. Quality Rules

Build wajib sukses.

Tidak boleh:

- Compile Error
- Critical Warning
- Circular Dependency
- Duplicate Bean
- Duplicate Annotation
- N+1 Query
- Hardcoded Credential

---

# 15. Testing Strategy

Testing dilakukan secara manual oleh Developer.

Checklist:

- QA Review
- QC Review
- Manual Functional Testing

Tidak menggunakan auto-generated testing dari AI sebagai sumber validasi utama.

---

# 16. Deployment Target

Backend:

Ubuntu Server

Database:

Supabase PostgreSQL

Storage:

Supabase Storage

Reverse Proxy:

Nginx

---

# 17. Future Roadmap

- Kitchen Display System (KDS)
- Printer Integration
- Voucher
- Discount Campaign
- Customer Loyalty
- Multi Branch
- Mobile Application

---

# 18. Current Project Progress

Completed:

✅ Step 1 - 8.6 Architecture & Planning

✅ Step 9 Project Bootstrap

✅ Step 10 Database Foundation

✅ Step 10.5 Database Optimization

✅ Step 11 Entity Layer

✅ Step 12 Repository Layer

Next Step:

🔜 Step 13 DTO + MapStruct + BaseResponse

---

# FINAL RULE

Priority Order:

1. PRD.md
2. SDD.md
3. Database Design
4. Entity Design
5. Repository Design

Jika terjadi konflik, AI wajib mengikuti urutan prioritas tersebut.

PRD ini menjadi acuan utama seluruh pengembangan proyek Bakso Kalijogo Surabaya.