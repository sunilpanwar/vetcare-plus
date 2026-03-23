# Database Schema Design

## Overview
This document describes the database schema for the Chemist Shop Management System using H2 database.

## Entity Relationship Diagram

```
┌─────────────────────────────────────────────────────┐
│                    MEDICINE                         │
├─────────────────────────────────────────────────────┤
│ PK  id                BIGINT                        │
│ UK  barcode           VARCHAR(100)                  │
│     name              VARCHAR(255)                  │
│     manufacturer      VARCHAR(255)                  │
│     manufacturing_date DATE                         │
│     expiry_date       DATE                          │
│     mrp               DECIMAL(10,2)                 │
│     buying_price      DECIMAL(10,2)                 │
│     selling_price     DECIMAL(10,2)                 │
│     gst_percentage    DECIMAL(5,2)                  │
│     quantity          INTEGER                       │
│     description       TEXT                          │
│     category          VARCHAR(100)                  │
│     is_active         BOOLEAN                       │
│     created_at        TIMESTAMP                     │
│     updated_at        TIMESTAMP                     │
└─────────────────────────────────────────────────────┘
```

## Table: MEDICINE

### Purpose
Stores all medicine inventory information including pricing, stock, and expiry details.

### Columns

| Column Name | Data Type | Constraints | Description |
|------------|-----------|-------------|-------------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier for each medicine |
| barcode | VARCHAR(100) | UNIQUE, NOT NULL | Unique barcode for medicine identification |
| name | VARCHAR(255) | NOT NULL | Medicine name |
| manufacturer | VARCHAR(255) | NULL | Manufacturer/Company name |
| manufacturing_date | DATE | NULL | Date of manufacturing |
| expiry_date | DATE | NOT NULL | Expiry date of medicine |
| mrp | DECIMAL(10,2) | NOT NULL | Maximum Retail Price |
| buying_price | DECIMAL(10,2) | NOT NULL | Purchase/buying price |
| selling_price | DECIMAL(10,2) | NOT NULL | Selling price to customer |
| gst_percentage | DECIMAL(5,2) | NULL | GST percentage (e.g., 5.00, 12.00, 18.00) |
| quantity | INTEGER | NOT NULL, DEFAULT 0 | Current stock quantity |
| description | TEXT | NULL | Additional medicine details |
| category | VARCHAR(100) | NULL | Medicine category (e.g., Tablet, Syrup, Injection) |
| is_active | BOOLEAN | NOT NULL, DEFAULT TRUE | Soft delete flag |
| created_at | TIMESTAMP | NOT NULL, DEFAULT CURRENT_TIMESTAMP | Record creation timestamp |
| updated_at | TIMESTAMP | NOT NULL, DEFAULT CURRENT_TIMESTAMP | Last update timestamp |

### Indexes

```sql
-- Primary Key Index (automatic)
CREATE INDEX pk_medicine ON medicine(id);

-- Unique Index for barcode
CREATE UNIQUE INDEX uk_medicine_barcode ON medicine(barcode);

-- Performance Indexes
CREATE INDEX idx_medicine_name ON medicine(name);
CREATE INDEX idx_medicine_expiry_date ON medicine(expiry_date);
CREATE INDEX idx_medicine_category ON medicine(category);
CREATE INDEX idx_medicine_quantity ON medicine(quantity);
CREATE INDEX idx_medicine_is_active ON medicine(is_active);
```

### Constraints

```sql
-- Check Constraints
ALTER TABLE medicine ADD CONSTRAINT chk_quantity_positive 
    CHECK (quantity >= 0);

ALTER TABLE medicine ADD CONSTRAINT chk_prices_positive 
    CHECK (mrp > 0 AND buying_price > 0 AND selling_price > 0);

ALTER TABLE medicine ADD CONSTRAINT chk_expiry_after_mfg 
    CHECK (expiry_date > manufacturing_date OR manufacturing_date IS NULL);

ALTER TABLE medicine ADD CONSTRAINT chk_gst_valid 
    CHECK (gst_percentage >= 0 AND gst_percentage <= 100);
```

## Sample Data

```sql
INSERT INTO medicine (
    barcode, name, manufacturer, manufacturing_date, expiry_date,
    mrp, buying_price, selling_price, gst_percentage, quantity,
    description, category, is_active
) VALUES 
(
    '8901234567890',
    'Paracetamol 500mg',
    'ABC Pharma',
    '2024-01-15',
    '2026-01-15',
    50.00,
    35.00,
    45.00,
    12.00,
    100,
    'Pain reliever and fever reducer',
    'Tablet',
    TRUE
),
(
    '8901234567891',
    'Amoxicillin 250mg',
    'XYZ Pharma',
    '2024-02-20',
    '2025-08-20',
    120.00,
    85.00,
    110.00,
    12.00,
    50,
    'Antibiotic for bacterial infections',
    'Capsule',
    TRUE
),
(
    '8901234567892',
    'Cough Syrup 100ml',
    'DEF Pharma',
    '2024-03-10',
    '2025-03-10',
    85.00,
    60.00,
    75.00,
    18.00,
    30,
    'Relief from cough and cold',
    'Syrup',
    TRUE
);
```

## Common Queries

### 1. Find Medicine by Barcode
```sql
SELECT * FROM medicine 
WHERE barcode = '8901234567890' 
AND is_active = TRUE;
```

### 2. Search Medicine by Name
```sql
SELECT * FROM medicine 
WHERE LOWER(name) LIKE LOWER('%paracetamol%') 
AND is_active = TRUE
ORDER BY name;
```

### 3. Find Expired Medicines
```sql
SELECT * FROM medicine 
WHERE expiry_date < CURRENT_DATE 
AND is_active = TRUE
ORDER BY expiry_date;
```

### 4. Find Medicines Expiring Soon (within 30 days)
```sql
SELECT * FROM medicine 
WHERE expiry_date BETWEEN CURRENT_DATE AND DATEADD('DAY', 30, CURRENT_DATE)
AND is_active = TRUE
ORDER BY expiry_date;
```

### 5. Find Low Stock Medicines
```sql
SELECT * FROM medicine 
WHERE quantity < 10 
AND is_active = TRUE
ORDER BY quantity;
```

### 6. Get Stock Value
```sql
SELECT 
    SUM(quantity * buying_price) as total_buying_value,
    SUM(quantity * selling_price) as total_selling_value,
    SUM(quantity * selling_price) - SUM(quantity * buying_price) as potential_profit
FROM medicine 
WHERE is_active = TRUE;
```

### 7. Category-wise Stock Count
```sql
SELECT 
    category,
    COUNT(*) as medicine_count,
    SUM(quantity) as total_quantity
FROM medicine 
WHERE is_active = TRUE
GROUP BY category
ORDER BY medicine_count DESC;
```

### 8. Get All Active Medicines with Stock Status
```sql
SELECT 
    id,
    barcode,
    name,
    manufacturer,
    expiry_date,
    quantity,
    selling_price,
    CASE 
        WHEN quantity = 0 THEN 'Out of Stock'
        WHEN quantity < 10 THEN 'Low Stock'
        ELSE 'In Stock'
    END as stock_status,
    CASE 
        WHEN expiry_date < CURRENT_DATE THEN 'Expired'
        WHEN expiry_date < DATEADD('DAY', 30, CURRENT_DATE) THEN 'Expiring Soon'
        ELSE 'Valid'
    END as expiry_status
FROM medicine 
WHERE is_active = TRUE
ORDER BY name;
```

## Data Validation Rules

### Application Level Validations

1. **Barcode**
   - Must be unique
   - Cannot be empty
   - Length: 1-100 characters
   - Format: Alphanumeric

2. **Name**
   - Cannot be empty
   - Length: 1-255 characters

3. **Dates**
   - Expiry date must be in the future (at time of entry)
   - Manufacturing date must be before expiry date
   - Both dates should be valid dates

4. **Prices**
   - All prices must be positive numbers
   - Selling price should typically be greater than buying price (warning if not)
   - MRP should be greater than or equal to selling price (warning if not)
   - Format: Up to 10 digits with 2 decimal places

5. **GST Percentage**
   - Must be between 0 and 100
   - Common values: 0, 5, 12, 18, 28
   - Format: Up to 5 digits with 2 decimal places

6. **Quantity**
   - Must be non-negative integer
   - Warning if quantity is 0 (out of stock)
   - Alert if quantity is below threshold (e.g., < 10)

7. **Category**
   - Optional field
   - Suggested values: Tablet, Capsule, Syrup, Injection, Ointment, Drops, etc.

## Database Maintenance

### Backup Strategy
```sql
-- H2 Database Backup
SCRIPT TO 'backup/chemist-shop-backup.sql';

-- Restore from backup
RUNSCRIPT FROM 'backup/chemist-shop-backup.sql';
```

### Archive Old Records
```sql
-- Soft delete expired medicines older than 1 year
UPDATE medicine 
SET is_active = FALSE 
WHERE expiry_date < DATEADD('YEAR', -1, CURRENT_DATE)
AND is_active = TRUE;
```

### Data Cleanup
```sql
-- Remove test data (if needed)
DELETE FROM medicine WHERE name LIKE 'TEST%';

-- Reset auto-increment (H2)
ALTER TABLE medicine ALTER COLUMN id RESTART WITH 1;
```

## Performance Considerations

1. **Indexing Strategy**
   - Primary key on `id` for fast lookups
   - Unique index on `barcode` for quick barcode searches
   - Index on `name` for name-based searches
   - Index on `expiry_date` for expiry checks
   - Index on `quantity` for stock queries

2. **Query Optimization**
   - Use prepared statements to prevent SQL injection
   - Use pagination for large result sets
   - Cache frequently accessed data
   - Use appropriate fetch sizes

3. **Connection Pooling**
   - Configure HikariCP for optimal performance
   - Set appropriate pool size based on usage

## Future Schema Extensions

### For Sales Module
```sql
CREATE TABLE sale (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    sale_date TIMESTAMP NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    discount DECIMAL(10,2) DEFAULT 0,
    final_amount DECIMAL(10,2) NOT NULL,
    payment_method VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE sale_item (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    sale_id BIGINT NOT NULL,
    medicine_id BIGINT NOT NULL,
    quantity INTEGER NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (sale_id) REFERENCES sale(id),
    FOREIGN KEY (medicine_id) REFERENCES medicine(id)
);
```

### For Supplier Module
```sql
CREATE TABLE supplier (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    contact_person VARCHAR(255),
    phone VARCHAR(20),
    email VARCHAR(100),
    address TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

ALTER TABLE medicine ADD COLUMN supplier_id BIGINT;
ALTER TABLE medicine ADD FOREIGN KEY (supplier_id) REFERENCES supplier(id);
```

### For User Management
```sql
CREATE TABLE user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Migration from H2 to MySQL

When ready to migrate to MySQL, only configuration changes are needed:

```properties
# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/chemist_shop
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

The schema and queries remain the same due to JPA abstraction.