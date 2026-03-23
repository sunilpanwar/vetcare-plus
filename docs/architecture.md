# Chemist Shop Management System - Architecture Design

## Project Overview
A desktop application for managing chemist shop inventory with barcode scanning capability, built using Spring Boot, JavaFX, and H2 database.

## Technology Stack
- **Backend Framework**: Spring Boot 3.x
- **UI Framework**: JavaFX 21
- **Database**: H2 (file-based for data persistence)
- **Build Tool**: Maven
- **Java Version**: Java 17 or higher
- **ORM**: Spring Data JPA with Hibernate

## System Architecture

### Layered Architecture Pattern

```
┌─────────────────────────────────────────┐
│         Presentation Layer              │
│         (JavaFX UI)                     │
│  - FXML Views                           │
│  - Controllers                          │
│  - UI Components                        │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│         Service Layer                   │
│  - Business Logic                       │
│  - Validation                           │
│  - Transaction Management               │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│         Repository Layer                │
│  - Spring Data JPA Repositories         │
│  - Database Operations                  │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│         Data Layer                      │
│  - H2 Database (File-based)             │
│  - Entity Models                        │
└─────────────────────────────────────────┘
```

## Database Schema

### Medicine Table
```sql
CREATE TABLE medicine (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    barcode VARCHAR(100) UNIQUE NOT NULL,
    name VARCHAR(255) NOT NULL,
    manufacturer VARCHAR(255),
    manufacturing_date DATE,
    expiry_date DATE NOT NULL,
    mrp DECIMAL(10,2) NOT NULL,
    buying_price DECIMAL(10,2) NOT NULL,
    selling_price DECIMAL(10,2) NOT NULL,
    gst_percentage DECIMAL(5,2),
    quantity INTEGER NOT NULL DEFAULT 0,
    description TEXT,
    category VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);

CREATE INDEX idx_barcode ON medicine(barcode);
CREATE INDEX idx_name ON medicine(name);
CREATE INDEX idx_expiry_date ON medicine(expiry_date);
```

## Project Structure

```
chemist-shop-management/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── chemist/
│   │   │           ├── ChemistShopApplication.java
│   │   │           ├── config/
│   │   │           │   ├── DatabaseConfig.java
│   │   │           │   └── JavaFXConfig.java
│   │   │           ├── model/
│   │   │           │   └── Medicine.java
│   │   │           ├── repository/
│   │   │           │   └── MedicineRepository.java
│   │   │           ├── service/
│   │   │           │   ├── MedicineService.java
│   │   │           │   └── MedicineServiceImpl.java
│   │   │           ├── dto/
│   │   │           │   └── MedicineDTO.java
│   │   │           ├── ui/
│   │   │           │   ├── MainApplication.java
│   │   │           │   └── controller/
│   │   │           │       ├── MainController.java
│   │   │           │       ├── AddMedicineController.java
│   │   │           │       ├── EditMedicineController.java
│   │   │           │       └── ViewMedicineController.java
│   │   │           └── util/
│   │   │               ├── ValidationUtil.java
│   │   │               └── DateUtil.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── fxml/
│   │       │   ├── main-view.fxml
│   │       │   ├── add-medicine.fxml
│   │       │   ├── edit-medicine.fxml
│   │       │   └── view-medicine.fxml
│   │       ├── css/
│   │       │   └── styles.css
│   │       └── data/
│   │           └── chemist-shop.mv.db (H2 database file)
│   └── test/
│       └── java/
│           └── com/
│               └── chemist/
│                   ├── service/
│                   │   └── MedicineServiceTest.java
│                   └── repository/
│                       └── MedicineRepositoryTest.java
├── docs/
│   ├── architecture.md (this file)
│   ├── database-schema.md
│   └── user-guide.md
├── pom.xml
└── README.md
```

## Core Components

### 1. Entity Model (Medicine.java)
```java
@Entity
@Table(name = "medicine")
public class Medicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String barcode;
    
    @Column(nullable = false)
    private String name;
    
    private String manufacturer;
    private LocalDate manufacturingDate;
    
    @Column(nullable = false)
    private LocalDate expiryDate;
    
    @Column(nullable = false)
    private BigDecimal mrp;
    
    @Column(nullable = false)
    private BigDecimal buyingPrice;
    
    @Column(nullable = false)
    private BigDecimal sellingPrice;
    
    private BigDecimal gstPercentage;
    
    @Column(nullable = false)
    private Integer quantity;
    
    private String description;
    private String category;
    
    @Column(nullable = false)
    private Boolean isActive = true;
    
    @CreatedDate
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
```

### 2. Repository Layer
```java
@Repository
public interface MedicineRepository extends JpaRepository<Medicine, Long> {
    Optional<Medicine> findByBarcode(String barcode);
    List<Medicine> findByNameContainingIgnoreCase(String name);
    List<Medicine> findByExpiryDateBefore(LocalDate date);
    List<Medicine> findByQuantityLessThan(Integer quantity);
    List<Medicine> findByIsActiveTrue();
}
```

### 3. Service Layer
```java
@Service
public interface MedicineService {
    Medicine saveMedicine(MedicineDTO medicineDTO);
    Medicine updateMedicine(Long id, MedicineDTO medicineDTO);
    void deleteMedicine(Long id);
    Optional<Medicine> findById(Long id);
    Optional<Medicine> findByBarcode(String barcode);
    List<Medicine> findAll();
    List<Medicine> searchByName(String name);
    List<Medicine> findExpiredMedicines();
    List<Medicine> findLowStockMedicines(Integer threshold);
}
```

### 4. JavaFX UI Components

#### Main Dashboard Features:
- **Medicine List View**: TableView displaying all medicines
- **Search Bar**: Search by name or barcode
- **Action Buttons**: Add, Edit, Delete, Refresh
- **Quick Stats**: Total medicines, Low stock count, Expired count

#### Add/Edit Medicine Form Fields:
- Barcode (text field with validation)
- Medicine Name (required)
- Manufacturer
- Manufacturing Date (date picker)
- Expiry Date (date picker, required)
- MRP (decimal field)
- Buying Price (decimal field)
- Selling Price (decimal field)
- GST Percentage (decimal field)
- Quantity (integer field)
- Category (combo box)
- Description (text area)

## Key Features Implementation

### 1. Barcode Management
- Manual barcode entry (text field)
- Barcode validation (unique constraint)
- Future-ready for scanner integration (just read input from scanner device)

### 2. Stock Management
- Track current quantity
- Update quantity on add/edit
- Display stock status (In Stock, Low Stock, Out of Stock)

### 3. Expiry Date Tracking
- Store expiry date for each medicine
- Visual indicators for expired medicines
- Filter to view expired medicines

### 4. Search Functionality
- Search by medicine name (partial match)
- Search by barcode (exact match)
- Filter by category
- Sort by various fields

### 5. Data Validation
- Required field validation
- Date validation (expiry > manufacturing)
- Price validation (selling > buying)
- Unique barcode validation
- Quantity validation (non-negative)

## H2 Database Configuration

### application.properties
```properties
# H2 Database Configuration (File-based)
spring.datasource.url=jdbc:h2:file:./data/chemist-shop
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=admin
spring.datasource.password=admin

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# H2 Console (for development)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Application Configuration
spring.application.name=Chemist Shop Management
```

## Maven Dependencies (pom.xml)

```xml
<dependencies>
    <!-- Spring Boot Starter -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    
    <!-- H2 Database -->
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>
    
    <!-- JavaFX -->
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-controls</artifactId>
        <version>21</version>
    </dependency>
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-fxml</artifactId>
        <version>21</version>
    </dependency>
    
    <!-- Lombok (optional, for reducing boilerplate) -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
    
    <!-- Validation -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>
</dependencies>
```

## Future Enhancements (Extensibility)

The architecture is designed to easily accommodate:

1. **Barcode Scanner Integration**
   - Add scanner device driver
   - Implement scanner input handler
   - Map scanner input to barcode field

2. **Sales Module**
   - Add Sale entity and repository
   - Implement billing functionality
   - Stock deduction on sale

3. **Reports Module**
   - Sales reports
   - Inventory reports
   - Expiry reports
   - GST reports

4. **User Management**
   - Add User entity
   - Implement authentication
   - Role-based access control

5. **Supplier Management**
   - Add Supplier entity
   - Link medicines to suppliers
   - Purchase order management

6. **Database Migration**
   - Easy switch from H2 to MySQL
   - Just change datasource configuration
   - No code changes required

## Development Workflow

1. **Setup Phase**
   - Create Maven project
   - Add dependencies
   - Configure H2 database

2. **Backend Development**
   - Create entity models
   - Implement repositories
   - Develop service layer
   - Add validation

3. **Frontend Development**
   - Design FXML layouts
   - Create controllers
   - Implement event handlers
   - Style with CSS

4. **Integration**
   - Connect UI to services
   - Test CRUD operations
   - Handle errors gracefully

5. **Testing**
   - Unit tests for services
   - Integration tests
   - UI testing

## Best Practices

1. **Separation of Concerns**: Clear separation between UI, business logic, and data access
2. **Dependency Injection**: Use Spring's DI for loose coupling
3. **Exception Handling**: Proper error handling and user feedback
4. **Validation**: Input validation at multiple layers
5. **Transaction Management**: Use @Transactional for data consistency
6. **Code Reusability**: Create utility classes for common operations
7. **Documentation**: Javadoc for public APIs
8. **Version Control**: Use Git for source control

## Security Considerations

1. **Data Persistence**: H2 file-based storage with password protection
2. **Input Validation**: Prevent SQL injection and invalid data
3. **Backup Strategy**: Regular database backups
4. **Future**: Add user authentication when scaling

## Performance Optimization

1. **Database Indexing**: Index on barcode, name, and expiry_date
2. **Lazy Loading**: Use appropriate fetch strategies
3. **Connection Pooling**: Configure HikariCP for optimal performance
4. **Caching**: Consider adding cache for frequently accessed data

## Conclusion

This architecture provides a solid foundation for a chemist shop management system with:
- Clean, maintainable code structure
- Easy extensibility for future features
- Robust data persistence with H2
- Professional desktop UI with JavaFX
- Spring Boot's powerful features and ecosystem