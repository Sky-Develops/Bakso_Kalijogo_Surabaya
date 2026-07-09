-- V1__initial_schema.sql
-- Inisialisasi awal skema database Bakso Kalijogo (Enterprise Standard)
-- Revisi 10.5: Optimistic Locking, TIMESTAMPTZ, pgcrypto gen_random_uuid, Payment & Inventory separation

-- 1. Extensions
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- 2. Enum Types
CREATE TYPE user_role AS ENUM ('ADMIN', 'USER');
CREATE TYPE order_status AS ENUM ('PENDING', 'PROCESSING', 'COMPLETED', 'CANCELLED');
CREATE TYPE payment_status AS ENUM ('UNPAID', 'PAID', 'REFUNDED', 'FAILED');
CREATE TYPE payment_method AS ENUM ('CASH', 'QRIS', 'TRANSFER', 'E_WALLET');
CREATE TYPE table_status AS ENUM ('AVAILABLE', 'OCCUPIED', 'RESERVED');
CREATE TYPE order_type AS ENUM ('DINE_IN', 'TAKE_AWAY');
CREATE TYPE inventory_transaction_type AS ENUM ('IN', 'OUT', 'ADJUSTMENT');

-- 3. Tables

-- Table: users
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    role user_role NOT NULL DEFAULT 'USER',
    
    -- OAuth2 Specific Fields
    google_id VARCHAR(255) UNIQUE,
    avatar_url VARCHAR(500),
    
    -- Audit & Soft Delete Columns
    created_by VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    deleted_by VARCHAR(255),
    
    -- Optimistic Locking
    version INT NOT NULL DEFAULT 0
);

-- Table: categories
CREATE TABLE categories (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL UNIQUE,
    
    -- Audit & Soft Delete Columns
    created_by VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    deleted_by VARCHAR(255),
    
    -- Optimistic Locking
    version INT NOT NULL DEFAULT 0
);

-- Table: products
CREATE TABLE products (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    sku VARCHAR(100) UNIQUE,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(19, 2) NOT NULL CHECK (price >= 0),
    image_url VARCHAR(500),
    is_available BOOLEAN NOT NULL DEFAULT TRUE,
    is_best_seller BOOLEAN NOT NULL DEFAULT FALSE,
    category_id UUID NOT NULL,
    
    -- Audit & Soft Delete Columns
    created_by VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    deleted_by VARCHAR(255),
    
    -- Optimistic Locking
    version INT NOT NULL DEFAULT 0,
    
    CONSTRAINT fk_products_category FOREIGN KEY (category_id) REFERENCES categories (id) ON DELETE RESTRICT
);

-- Table: tables
CREATE TABLE tables (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    table_number INT NOT NULL UNIQUE CHECK (table_number > 0),
    status table_status NOT NULL DEFAULT 'AVAILABLE',
    qr_token VARCHAR(255) UNIQUE, -- Token validasi scan QR
    
    -- Audit & Soft Delete Columns
    created_by VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    deleted_by VARCHAR(255),
    
    -- Optimistic Locking
    version INT NOT NULL DEFAULT 0
);

-- Table: orders
CREATE TABLE orders (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    order_number VARCHAR(100) NOT NULL UNIQUE,
    status order_status NOT NULL DEFAULT 'PENDING',
    type order_type NOT NULL,
    
    -- POS Calculation Fields
    subtotal DECIMAL(19, 2) NOT NULL DEFAULT 0 CHECK (subtotal >= 0),
    discount_amount DECIMAL(19, 2) NOT NULL DEFAULT 0 CHECK (discount_amount >= 0),
    tax_amount DECIMAL(19, 2) NOT NULL DEFAULT 0 CHECK (tax_amount >= 0),
    service_charge DECIMAL(19, 2) NOT NULL DEFAULT 0 CHECK (service_charge >= 0),
    grand_total DECIMAL(19, 2) NOT NULL DEFAULT 0 CHECK (grand_total >= 0),
    
    table_id UUID,
    user_id UUID,
    
    -- Audit & Soft Delete Columns
    created_by VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    deleted_by VARCHAR(255),
    
    -- Optimistic Locking
    version INT NOT NULL DEFAULT 0,
    
    CONSTRAINT fk_orders_table FOREIGN KEY (table_id) REFERENCES tables (id) ON DELETE SET NULL,
    CONSTRAINT fk_orders_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE SET NULL
);

-- Table: order_items
CREATE TABLE order_items (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    order_id UUID NOT NULL,
    product_id UUID NOT NULL,
    quantity INT NOT NULL CHECK (quantity > 0),
    price DECIMAL(19, 2) NOT NULL CHECK (price >= 0),
    notes VARCHAR(500),
    
    -- Audit & Soft Delete Columns
    created_by VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    deleted_by VARCHAR(255),
    
    -- Optimistic Locking
    version INT NOT NULL DEFAULT 0,
    
    CONSTRAINT fk_order_items_order FOREIGN KEY (order_id) REFERENCES orders (id) ON DELETE CASCADE,
    CONSTRAINT fk_order_items_product FOREIGN KEY (product_id) REFERENCES products (id) ON DELETE RESTRICT
);

-- Table: payments
CREATE TABLE payments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    order_id UUID NOT NULL,
    amount DECIMAL(19, 2) NOT NULL CHECK (amount >= 0),
    method payment_method NOT NULL,
    status payment_status NOT NULL DEFAULT 'UNPAID',
    reference_number VARCHAR(255) UNIQUE, -- Midtrans/QRIS reference ID
    
    -- Audit & Soft Delete Columns
    created_by VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    deleted_by VARCHAR(255),
    
    -- Optimistic Locking
    version INT NOT NULL DEFAULT 0,
    
    CONSTRAINT fk_payments_order FOREIGN KEY (order_id) REFERENCES orders (id) ON DELETE RESTRICT
);

-- Table: suppliers
CREATE TABLE suppliers (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    contact VARCHAR(100),
    address TEXT,
    
    -- Audit & Soft Delete Columns
    created_by VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    deleted_by VARCHAR(255),
    
    -- Optimistic Locking
    version INT NOT NULL DEFAULT 0
);

-- Table: inventory_items
CREATE TABLE inventory_items (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    stock DECIMAL(10, 2) NOT NULL DEFAULT 0 CHECK (stock >= 0),
    unit VARCHAR(50) NOT NULL,
    supplier_id UUID,
    
    -- Audit & Soft Delete Columns
    created_by VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    deleted_by VARCHAR(255),
    
    -- Optimistic Locking
    version INT NOT NULL DEFAULT 0,
    
    CONSTRAINT fk_inventory_supplier FOREIGN KEY (supplier_id) REFERENCES suppliers (id) ON DELETE SET NULL
);

-- Table: inventory_transactions
CREATE TABLE inventory_transactions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    inventory_item_id UUID NOT NULL,
    type inventory_transaction_type NOT NULL, -- IN, OUT, ADJUSTMENT
    quantity DECIMAL(10, 2) NOT NULL CHECK (quantity > 0),
    remarks TEXT,
    
    -- Audit & Soft Delete Columns
    created_by VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    deleted_by VARCHAR(255),
    
    -- Optimistic Locking
    version INT NOT NULL DEFAULT 0,
    
    CONSTRAINT fk_transaction_inventory FOREIGN KEY (inventory_item_id) REFERENCES inventory_items (id) ON DELETE RESTRICT
);


-- 4. Indexes
CREATE INDEX idx_products_category_id ON products(category_id) WHERE is_deleted = false;
CREATE INDEX idx_orders_table_id ON orders(table_id) WHERE is_deleted = false;
CREATE INDEX idx_orders_user_id ON orders(user_id) WHERE is_deleted = false;
CREATE INDEX idx_orders_order_number ON orders(order_number) WHERE is_deleted = false;
CREATE INDEX idx_order_items_order_id ON order_items(order_id) WHERE is_deleted = false;
CREATE INDEX idx_order_items_product_id ON order_items(product_id) WHERE is_deleted = false;
CREATE INDEX idx_payments_order_id ON payments(order_id) WHERE is_deleted = false;
CREATE INDEX idx_inventory_items_supplier_id ON inventory_items(supplier_id) WHERE is_deleted = false;
CREATE INDEX idx_inventory_transactions_item_id ON inventory_transactions(inventory_item_id) WHERE is_deleted = false;
