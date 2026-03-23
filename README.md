# VetCare Plus System

A comprehensive Spring Boot application for managing veterinary care inventory with persistent H2 database storage.

## 🎯 Features

- **Medicine Inventory Management**: Complete CRUD operations for medicines
- **Persistent Storage**: H2 file-based database (data persists after restart)
- **Barcode Support**: Unique barcode tracking for each medicine
- **Stock Management**: Track quantities and stock levels
- **Expiry Tracking**: Monitor medicine expiry dates
- **Pricing Management**: MRP, buying price, selling price, and GST
- **Search & Filter**: Find medicines by name, barcode, category, etc.
- **Business Logic**: Validation, soft delete, and calculated fields

## 🛠️ Technology Stack

- **Java**: 17
- **Spring Boot**: 3.2.3
- **Spring Data JPA**: Database operations
- **H2 Database**: File-based persistent storage
- **Lombok**: Reduce boilerplate code
- **Maven**: Build and dependency management
- **JUnit 5**: Testing framework

## 📋 Prerequisites

- JDK 17 or higher
- Maven 3.6 or higher

## 🚀 Getting Started

### 1. Clone or Navigate to Project Directory

```bash
cd /Users/c2096299/Documents/learningProjects/chemist-shop-management
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/chemist-shop-management-1.0.0.jar
```

### 4. Access H2 Console

Once the application starts, you can access the H2 database console:

- **URL**: http://localhost:8080/h2-console
- **JDBC URL**: `jdbc:h2:file:./data/chemist-shop`
- **Username**: `admin`
- **Password**: `admin`

## 📁 Project Structure

```
chemist-shop-management/
├── src/
│   ├── main/
│   │   ├── java/com/chemist/
│   │   │   ├── ChemistShopApplication.java    # Main application class
│   │   │   ├── model/
│   │   │   │   └── Medicine.java              # Entity class
│   │   │   ├── repository/
│   │   │   │   └── MedicineRepository.java    # Data access layer
│   │   │   ├── service/
│   │   │   │   ├── MedicineService.java       # Service interface
│   │   │   │   └── MedicineServiceImpl.java   # Service implementation
│   │   │   ├── dto/
│   │   │   │   └── MedicineDTO.java           # Data transfer object
│   │   │   └── util/
│   │   │       ├── ValidationUtil.java        # Validation utilities
│   │   │       └── DateUtil.java              # Date utilities
│   │   └── resources/
│   │       └── application.properties         # Configuration
│   └── test/
│       └── java/com/chemist/
│           └── ChemistShopApplicationTests.java
├── data/                                       # H2 database files (auto-created)
├── docs/                                       # Documentation
├── pom.xml                                     # Maven configuration
└── README.md                                   # This file
```

## 💾 Database Configuration

The application uses H2 database in **file-based mode** to ensure data persistence:

```properties
spring.datasource.url=jdbc:h2:file:./data/chemist-shop
```

**Important**: Data is stored in the `./data/` directory and will **NOT** be lost after application restart.

## 🗄️ Database Schema

### Medicine Table

| Column | Type | Description |
|--------|------|-------------|
| id | BIGINT | Primary key (auto-increment) |
| barcode | VARCHAR(100) | Unique barcode |
| name | VARCHAR(255) | Medicine name |
| manufacturer | VARCHAR(255) | Manufacturer name |
| manufacturing_date | DATE | Manufacturing date |
| expiry_date | DATE | Expiry date |
| mrp | DECIMAL(10,2) | Maximum retail price |
| buying_price | DECIMAL(10,2) | Purchase price |
| selling_price | DECIMAL(10,2) | Selling price |
| gst_percentage | DECIMAL(5,2) | GST percentage |
| quantity | INTEGER | Current stock |
| description | TEXT | Additional details |
| category | VARCHAR(100) | Medicine category |
| is_active | BOOLEAN | Active status (soft delete) |
| created_at | TIMESTAMP | Creation timestamp |
| updated_at | TIMESTAMP | Last update timestamp |

## 🔧 API Usage Examples

### Using MedicineService

```java
@Autowired
private MedicineService medicineService;

// Create a new medicine
MedicineDTO dto = new MedicineDTO();
dto.setBarcode("8901234567890");
dto.setName("Paracetamol 500mg");
dto.setManufacturer("ABC Pharma");
dto.setExpiryDate(LocalDate.of(2026, 1, 15));
dto.setMrp(new BigDecimal("50.00"));
dto.setBuyingPrice(new BigDecimal("35.00"));
dto.setSellingPrice(new BigDecimal("45.00"));
dto.setGstPercentage(new BigDecimal("12.00"));
dto.setQuantity(100);
dto.setCategory("Tablet");

Medicine medicine = medicineService.saveMedicine(dto);

// Find all medicines
List<Medicine> medicines = medicineService.findAll();

// Search by name
List<Medicine> results = medicineService.searchByName("paracetamol");

// Find expired medicines
List<Medicine> expired = medicineService.findExpiredMedicines();

// Find low stock medicines
List<Medicine> lowStock = medicineService.findLowStockMedicines(10);
```

## 🧪 Running Tests

```bash
mvn test
```

## 📊 Key Features Explained

### 1. Persistent Storage
- Data is stored in `./data/chemist-shop.mv.db` file
- Database persists across application restarts
- No data loss on shutdown

### 2. Soft Delete
- Medicines are not permanently deleted
- `is_active` flag is set to `false`
- Can be restored if needed

### 3. Validation
- Barcode uniqueness check
- Date validation (expiry > manufacturing)
- Price validation (positive values)
- Quantity validation (non-negative)

### 4. Calculated Fields
- Profit per unit
- Stock value
- Potential revenue
- Stock status
- Expiry status

### 5. Search & Filter
- Search by name (case-insensitive)
- Find by barcode
- Filter by category
- Filter by manufacturer
- Find expired medicines
- Find low stock items

## 🔐 Security Notes

- H2 console is enabled for development
- Default credentials should be changed in production
- Consider disabling H2 console in production

## 📝 Future Enhancements

- JavaFX UI implementation
- Barcode scanner integration
- Sales and billing module
- Reports generation
- User authentication
- Role-based access control
- Backup and restore functionality

## 📚 Documentation

For detailed documentation, see:
- [Architecture Design](docs/architecture.md)
- [Database Schema](docs/database-schema.md)
- [Implementation Plan](docs/implementation-plan.md)
- [UI Design](docs/ui-design.md)

## 🤝 Contributing

This is a learning project. Feel free to fork and enhance!

## 📄 License

This project is for educational purposes.

## 👨‍💻 Author

Created as part of a learning project for veterinary care management.

---

**Note**: This is the backend implementation. JavaFX UI will be added in the next phase.