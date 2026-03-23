# Implementation Plan - Chemist Shop Management System

## Overview
This document provides a step-by-step implementation plan for building the Chemist Shop Management System.

## Development Phases

### Phase 1: Project Setup and Configuration
**Goal**: Set up the project structure and configure all necessary dependencies

#### Step 1.1: Create Maven Project Structure
```bash
cd /Users/c2096299/Documents/learningProjects/chemist-shop-management
```

Create the following directory structure:
```
src/main/java/com/chemist/
src/main/resources/
src/main/resources/fxml/
src/main/resources/css/
src/test/java/com/chemist/
data/
```

#### Step 1.2: Create pom.xml
Configure Maven with all required dependencies:
- Spring Boot Starter Data JPA
- H2 Database
- JavaFX Controls and FXML
- Lombok (optional)
- Spring Boot Starter Validation
- Spring Boot Starter Test

#### Step 1.3: Create application.properties
Configure:
- H2 database connection (file-based)
- JPA/Hibernate settings
- H2 console settings
- Application name and port

**Deliverables**:
- ✅ Complete project structure
- ✅ Configured pom.xml
- ✅ application.properties file

---

### Phase 2: Backend Development - Data Layer

#### Step 2.1: Create Entity Model
**File**: [`Medicine.java`](../src/main/java/com/chemist/model/Medicine.java)

Implement the Medicine entity with:
- All required fields (id, barcode, name, expiry_date, prices, quantity)
- Optional fields (manufacturer, manufacturing_date, gst, description, category)
- Audit fields (created_at, updated_at, is_active)
- JPA annotations (@Entity, @Table, @Column, @Id, @GeneratedValue)
- Validation annotations (@NotNull, @NotBlank, @Min, @Max)
- Getters, setters, constructors (or use Lombok)

**Key Points**:
- Unique constraint on barcode
- Proper data types (BigDecimal for prices, LocalDate for dates)
- Soft delete using is_active flag

#### Step 2.2: Create Repository Interface
**File**: [`MedicineRepository.java`](../src/main/java/com/chemist/repository/MedicineRepository.java)

Extend JpaRepository and add custom query methods:
- `findByBarcode(String barcode)`
- `findByNameContainingIgnoreCase(String name)`
- `findByExpiryDateBefore(LocalDate date)`
- `findByQuantityLessThan(Integer quantity)`
- `findByIsActiveTrue()`

**Deliverables**:
- ✅ Medicine entity class
- ✅ MedicineRepository interface
- ✅ Database schema auto-created by Hibernate

---

### Phase 3: Backend Development - Service Layer

#### Step 3.1: Create DTO (Data Transfer Object)
**File**: [`MedicineDTO.java`](../src/main/java/com/chemist/dto/MedicineDTO.java)

Create a DTO for transferring data between layers:
- All fields from Medicine entity
- Validation annotations
- Conversion methods (toEntity, fromEntity)

#### Step 3.2: Create Service Interface
**File**: [`MedicineService.java`](../src/main/java/com/chemist/service/MedicineService.java)

Define service methods:
- `saveMedicine(MedicineDTO dto)`
- `updateMedicine(Long id, MedicineDTO dto)`
- `deleteMedicine(Long id)` (soft delete)
- `findById(Long id)`
- `findByBarcode(String barcode)`
- `findAll()`
- `searchByName(String name)`
- `findExpiredMedicines()`
- `findLowStockMedicines(Integer threshold)`

#### Step 3.3: Implement Service
**File**: [`MedicineServiceImpl.java`](../src/main/java/com/chemist/service/MedicineServiceImpl.java)

Implement all service methods with:
- Business logic validation
- Transaction management (@Transactional)
- Error handling
- Logging

**Key Validations**:
- Barcode uniqueness
- Expiry date > Manufacturing date
- Positive prices and quantities
- Required fields validation

**Deliverables**:
- ✅ MedicineDTO class
- ✅ MedicineService interface
- ✅ MedicineServiceImpl class
- ✅ Business logic implementation

---

### Phase 4: Utility Classes

#### Step 4.1: Create ValidationUtil
**File**: [`ValidationUtil.java`](../src/main/java/com/chemist/util/ValidationUtil.java)

Utility methods for:
- Barcode format validation
- Price validation
- Date validation
- Quantity validation
- String validation (not empty, length checks)

#### Step 4.2: Create DateUtil
**File**: [`DateUtil.java`](../src/main/java/com/chemist/util/DateUtil.java)

Utility methods for:
- Date formatting
- Date parsing
- Days until expiry calculation
- Date comparison

**Deliverables**:
- ✅ ValidationUtil class
- ✅ DateUtil class

---

### Phase 5: JavaFX UI Development - FXML Layouts

#### Step 5.1: Create Main View FXML
**File**: [`main-view.fxml`](../src/main/resources/fxml/main-view.fxml)

Design the main dashboard with:
- Top section: Dashboard cards (Total Medicines, Low Stock, Expired)
- Middle section: Search bar and Add New button
- Bottom section: TableView with medicine list
- Action buttons: Edit, Delete, View

**Components**:
- VBox/BorderPane for layout
- HBox for horizontal sections
- TableView with columns
- TextField for search
- Buttons for actions

#### Step 5.2: Create Add Medicine FXML
**File**: [`add-medicine.fxml`](../src/main/resources/fxml/add-medicine.fxml)

Design the add medicine form with:
- Basic Information section (barcode, name, manufacturer, category, description)
- Dates section (manufacturing date, expiry date)
- Pricing & Stock section (MRP, buying price, selling price, GST, quantity)
- Action buttons (Save, Reset, Cancel)

**Components**:
- GridPane for form layout
- TextField for text inputs
- DatePicker for dates
- TextArea for description
- ComboBox for category
- Buttons for actions

#### Step 5.3: Create Edit Medicine FXML
**File**: [`edit-medicine.fxml`](../src/main/resources/fxml/edit-medicine.fxml)

Similar to add-medicine.fxml but:
- Pre-populated with existing data
- Update button instead of Save
- Display creation and update timestamps

#### Step 5.4: Create View Medicine FXML
**File**: [`view-medicine.fxml`](../src/main/resources/fxml/view-medicine.fxml)

Read-only view with:
- All medicine details displayed
- Calculated fields (profit, stock value, days until expiry)
- Status indicators (stock status, expiry status)
- Action buttons (Edit, Delete, Close)

**Deliverables**:
- ✅ main-view.fxml
- ✅ add-medicine.fxml
- ✅ edit-medicine.fxml
- ✅ view-medicine.fxml

---

### Phase 6: JavaFX UI Development - Controllers

#### Step 6.1: Create MainController
**File**: [`MainController.java`](../src/main/java/com/chemist/ui/controller/MainController.java)

Implement controller for main view:
- Initialize TableView with columns
- Load all medicines on startup
- Implement search functionality
- Handle Add New button click
- Handle Edit button click
- Handle Delete button click
- Handle View button click
- Refresh data functionality
- Update dashboard cards

**Key Methods**:
- `initialize()` - Setup UI components
- `loadMedicines()` - Load data into table
- `handleSearch()` - Search medicines
- `handleAddNew()` - Open add medicine dialog
- `handleEdit()` - Open edit medicine dialog
- `handleDelete()` - Delete medicine with confirmation
- `handleView()` - Open view medicine dialog
- `refreshData()` - Reload data

#### Step 6.2: Create AddMedicineController
**File**: [`AddMedicineController.java`](../src/main/java/com/chemist/ui/controller/AddMedicineController.java)

Implement controller for add medicine form:
- Bind form fields to MedicineDTO
- Implement form validation
- Handle Save button click
- Handle Reset button click
- Handle Cancel button click
- Show success/error messages

**Key Methods**:
- `initialize()` - Setup form
- `handleSave()` - Validate and save medicine
- `handleReset()` - Clear form
- `handleCancel()` - Close dialog
- `validateForm()` - Validate all fields
- `showAlert()` - Display messages

#### Step 6.3: Create EditMedicineController
**File**: [`EditMedicineController.java`](../src/main/java/com/chemist/ui/controller/EditMedicineController.java)

Similar to AddMedicineController but:
- Load existing medicine data
- Update instead of create
- Handle Update button click

#### Step 6.4: Create ViewMedicineController
**File**: [`ViewMedicineController.java`](../src/main/java/com/chemist/ui/controller/ViewMedicineController.java)

Implement controller for view medicine:
- Display all medicine details
- Calculate and display derived fields
- Handle Edit button click
- Handle Delete button click
- Handle Close button click

**Deliverables**:
- ✅ MainController class
- ✅ AddMedicineController class
- ✅ EditMedicineController class
- ✅ ViewMedicineController class

---

### Phase 7: JavaFX Application Setup

#### Step 7.1: Create JavaFX Main Application
**File**: [`MainApplication.java`](../src/main/java/com/chemist/ui/MainApplication.java)

Implement JavaFX Application class:
- Extend Application
- Override start() method
- Load main-view.fxml
- Set up primary stage
- Configure window properties

#### Step 7.2: Create Spring Boot Application
**File**: [`ChemistShopApplication.java`](../src/main/java/com/chemist/ChemistShopApplication.java)

Implement Spring Boot main class:
- @SpringBootApplication annotation
- Launch JavaFX application
- Initialize Spring context
- Configure component scanning

#### Step 7.3: Create Configuration Classes
**File**: [`DatabaseConfig.java`](../src/main/java/com/chemist/config/DatabaseConfig.java)
- Configure H2 database
- Set up connection pooling
- Configure JPA properties

**File**: [`JavaFXConfig.java`](../src/main/java/com/chemist/config/JavaFXConfig.java)
- Configure JavaFX with Spring
- Set up FXML loader with Spring context
- Configure scene and stage

**Deliverables**:
- ✅ MainApplication class
- ✅ ChemistShopApplication class
- ✅ Configuration classes

---

### Phase 8: Styling and UI Polish

#### Step 8.1: Create CSS Stylesheet
**File**: [`styles.css`](../src/main/resources/css/styles.css)

Define styles for:
- Buttons (primary, secondary, danger)
- Tables (rows, headers, selection)
- Forms (text fields, labels, validation)
- Cards (dashboard cards)
- Colors and fonts
- Spacing and padding

#### Step 8.2: Apply Styles to FXML
- Link CSS file to all FXML files
- Apply style classes to components
- Test visual appearance

**Deliverables**:
- ✅ styles.css file
- ✅ Styled UI components

---

### Phase 9: Testing

#### Step 9.1: Unit Tests for Service Layer
**File**: [`MedicineServiceTest.java`](../src/test/java/com/chemist/service/MedicineServiceTest.java)

Test cases for:
- Save medicine (valid and invalid data)
- Update medicine
- Delete medicine
- Find by ID
- Find by barcode
- Search by name
- Find expired medicines
- Find low stock medicines

#### Step 9.2: Integration Tests for Repository
**File**: [`MedicineRepositoryTest.java`](../src/test/java/com/chemist/repository/MedicineRepositoryTest.java)

Test cases for:
- CRUD operations
- Custom query methods
- Database constraints

#### Step 9.3: Manual UI Testing
Test scenarios:
- Add new medicine with valid data
- Add medicine with invalid data (validation)
- Edit existing medicine
- Delete medicine (with confirmation)
- Search medicines
- View medicine details
- Check dashboard statistics

**Deliverables**:
- ✅ Unit tests
- ✅ Integration tests
- ✅ Test coverage report

---

### Phase 10: Documentation and Deployment

#### Step 10.1: Code Documentation
- Add Javadoc comments to all public methods
- Document complex logic
- Add inline comments where necessary

#### Step 10.2: User Documentation
- Update README.md with setup instructions
- Create user guide
- Document common issues and solutions

#### Step 10.3: Build and Package
```bash
mvn clean package
```

Create executable JAR:
```bash
java -jar target/chemist-shop-management-1.0.0.jar
```

**Deliverables**:
- ✅ Complete documentation
- ✅ Executable JAR file
- ✅ User guide

---

## Implementation Checklist

### Backend
- [ ] Maven project setup
- [ ] pom.xml with dependencies
- [ ] application.properties configuration
- [ ] Medicine entity
- [ ] MedicineRepository
- [ ] MedicineDTO
- [ ] MedicineService interface
- [ ] MedicineServiceImpl
- [ ] ValidationUtil
- [ ] DateUtil

### Frontend
- [ ] main-view.fxml
- [ ] add-medicine.fxml
- [ ] edit-medicine.fxml
- [ ] view-medicine.fxml
- [ ] MainController
- [ ] AddMedicineController
- [ ] EditMedicineController
- [ ] ViewMedicineController
- [ ] MainApplication
- [ ] ChemistShopApplication
- [ ] styles.css

### Testing
- [ ] MedicineServiceTest
- [ ] MedicineRepositoryTest
- [ ] Manual UI testing

### Documentation
- [ ] Code documentation (Javadoc)
- [ ] README.md
- [ ] User guide

---

## Development Timeline

| Phase | Duration | Dependencies |
|-------|----------|--------------|
| Phase 1: Project Setup | 1 day | None |
| Phase 2: Data Layer | 1-2 days | Phase 1 |
| Phase 3: Service Layer | 2-3 days | Phase 2 |
| Phase 4: Utilities | 1 day | Phase 2 |
| Phase 5: FXML Layouts | 2-3 days | Phase 1 |
| Phase 6: Controllers | 3-4 days | Phase 3, 5 |
| Phase 7: Application Setup | 1-2 days | Phase 6 |
| Phase 8: Styling | 1-2 days | Phase 7 |
| Phase 9: Testing | 2-3 days | Phase 8 |
| Phase 10: Documentation | 1-2 days | Phase 9 |

**Total Estimated Time**: 15-25 days (depending on experience level)

---

## Best Practices

### Code Quality
1. Follow Java naming conventions
2. Keep methods small and focused (< 20 lines)
3. Use meaningful variable names
4. Avoid code duplication (DRY principle)
5. Handle exceptions properly
6. Use logging for debugging

### Git Workflow
1. Commit frequently with meaningful messages
2. Create feature branches for new features
3. Review code before merging
4. Keep commits atomic (one logical change per commit)

### Testing
1. Write tests before or alongside code (TDD)
2. Test edge cases and error scenarios
3. Aim for high code coverage (>80%)
4. Use meaningful test names

### Documentation
1. Document public APIs with Javadoc
2. Keep README.md up to date
3. Document complex algorithms
4. Add TODO comments for future improvements

---

## Troubleshooting Guide

### Common Issues During Development

**Issue**: Maven dependencies not downloading
- **Solution**: Check internet connection, run `mvn clean install -U`

**Issue**: JavaFX not found
- **Solution**: Ensure JavaFX dependencies are in pom.xml, check Java version compatibility

**Issue**: H2 database file locked
- **Solution**: Close all connections, restart application

**Issue**: FXML not loading
- **Solution**: Check file path, ensure FXML file is in resources folder

**Issue**: Spring beans not autowiring
- **Solution**: Check component scanning, ensure @Service/@Repository annotations

**Issue**: UI not updating after data changes
- **Solution**: Use ObservableList, call refresh methods

---

## Next Steps After Phase 1

### Phase 2 Features (Future)
1. **Sales Module**
   - Create Sale and SaleItem entities
   - Implement billing functionality
   - Generate invoices
   - Track sales history

2. **Alerts System**
   - Low stock notifications
   - Expiry date warnings
   - Automatic email alerts

3. **Reports**
   - Sales reports (daily, monthly, yearly)
   - Inventory reports
   - Profit analysis
   - GST reports

4. **Barcode Scanner Integration**
   - Add scanner device support
   - Real-time barcode input
   - Automatic medicine lookup

5. **User Management**
   - User authentication
   - Role-based access control
   - Activity logging

---

## Resources

### Documentation
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [JavaFX Documentation](https://openjfx.io/)
- [H2 Database Documentation](https://www.h2database.com/)
- [Spring Data JPA Documentation](https://spring.io/projects/spring-data-jpa)

### Tutorials
- Spring Boot with JavaFX integration
- JavaFX FXML and Scene Builder
- Spring Data JPA query methods
- H2 database configuration

### Tools
- Scene Builder (for visual FXML editing)
- IntelliJ IDEA (recommended IDE)
- Maven (build tool)
- Git (version control)

---

**Document Version**: 1.0  
**Last Updated**: March 2024  
**Status**: Ready for Implementation