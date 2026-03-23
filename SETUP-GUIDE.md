# Setup and Testing Guide

## 📋 Prerequisites

Before running the application, ensure you have:

1. **Java Development Kit (JDK) 17 or higher**
   - Check version: `java -version`
   - Download from: https://adoptium.net/

2. **Apache Maven 3.6 or higher**
   - Check version: `mvn -version`
   - Download from: https://maven.apache.org/download.cgi

## 🚀 Installation Steps

### Step 1: Install Maven (if not installed)

**macOS:**
```bash
brew install maven
```

**Linux:**
```bash
sudo apt-get install maven
```

**Windows:**
Download from https://maven.apache.org/download.cgi and add to PATH

### Step 2: Verify Installation

```bash
java -version
mvn -version
```

## 🏃 Running the Application

### Option 1: Using Maven

```bash
# Navigate to project directory
cd /Users/c2096299/Documents/learningProjects/chemist-shop-management

# Clean and build
mvn clean install

# Run the application
mvn spring-boot:run
```

### Option 2: Using JAR file

```bash
# Build the JAR
mvn clean package

# Run the JAR
java -jar target/chemist-shop-management-1.0.0.jar
```

### Option 3: Using IDE (IntelliJ IDEA / Eclipse)

1. Import the project as a Maven project
2. Wait for dependencies to download
3. Run `ChemistShopApplication.java` main method

## ✅ Verification Steps

### 1. Check Application Startup

When the application starts successfully, you should see:

```
==============================================
VetCare Plus System Started!
==============================================
H2 Console: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:file:./data/chemist-shop
Username: admin
Password: admin
==============================================
```

### 2. Access H2 Console

1. Open browser: http://localhost:8080/h2-console
2. Enter connection details:
   - **JDBC URL**: `jdbc:h2:file:./data/chemist-shop`
   - **Username**: `admin`
   - **Password**: `admin`
3. Click "Connect"

### 3. Verify Database Tables

Run this SQL query in H2 console:

```sql
SELECT * FROM MEDICINE;
```

You should see 5 sample medicines if DataInitializer ran successfully.

### 4. Test Data Persistence

1. **Add a new medicine** via H2 console:
```sql
INSERT INTO MEDICINE (barcode, name, manufacturer, expiry_date, mrp, buying_price, selling_price, quantity, category, is_active)
VALUES ('TEST001', 'Test Medicine', 'Test Pharma', '2025-12-31', 100.00, 70.00, 90.00, 50, 'Tablet', true);
```

2. **Stop the application** (Ctrl+C)

3. **Restart the application**:
```bash
mvn spring-boot:run
```

4. **Verify data persists**:
```sql
SELECT * FROM MEDICINE WHERE barcode = 'TEST001';
```

The test medicine should still be there! ✅

## 🗄️ Database File Location

The H2 database files are stored in:
```
./data/chemist-shop.mv.db
./data/chemist-shop.trace.db (if exists)
```

**Important**: These files contain all your data. Do NOT delete them unless you want to reset the database.

## 🧪 Running Tests

```bash
# Run all tests
mvn test

# Run specific test
mvn test -Dtest=ChemistShopApplicationTests

# Run tests with coverage
mvn clean test jacoco:report
```

## 📊 Sample Queries

### Get all active medicines
```sql
SELECT * FROM MEDICINE WHERE is_active = true;
```

### Find expired medicines
```sql
SELECT * FROM MEDICINE WHERE expiry_date < CURRENT_DATE AND is_active = true;
```

### Find low stock medicines (quantity < 10)
```sql
SELECT * FROM MEDICINE WHERE quantity < 10 AND is_active = true;
```

### Search by name
```sql
SELECT * FROM MEDICINE WHERE LOWER(name) LIKE '%paracetamol%';
```

### Get medicines by category
```sql
SELECT * FROM MEDICINE WHERE category = 'Tablet' AND is_active = true;
```

### Calculate total stock value
```sql
SELECT 
    SUM(quantity * buying_price) as total_buying_value,
    SUM(quantity * selling_price) as total_selling_value,
    SUM(quantity * selling_price) - SUM(quantity * buying_price) as potential_profit
FROM MEDICINE 
WHERE is_active = true;
```

## 🔧 Troubleshooting

### Issue: Port 8080 already in use

**Solution**: Change port in `application.properties`:
```properties
server.port=8081
```

### Issue: Database locked

**Solution**: 
1. Stop all running instances of the application
2. Delete `./data/chemist-shop.lock.db` if it exists
3. Restart the application

### Issue: Maven dependencies not downloading

**Solution**:
```bash
mvn clean install -U
```

### Issue: Java version mismatch

**Solution**: Ensure JDK 17 or higher is installed and set as JAVA_HOME

## 📝 Next Steps

1. ✅ Verify application starts successfully
2. ✅ Check H2 console access
3. ✅ Verify sample data loaded
4. ✅ Test data persistence after restart
5. ✅ Run unit tests
6. 🔜 Implement JavaFX UI (Phase 2)
7. 🔜 Add barcode scanner integration
8. 🔜 Implement sales module

## 🎯 Key Features to Test

### 1. CRUD Operations
- Create new medicine
- Read medicine details
- Update medicine information
- Delete medicine (soft delete)

### 2. Search & Filter
- Search by name
- Find by barcode
- Filter by category
- Find expired medicines
- Find low stock items

### 3. Business Logic
- Barcode uniqueness validation
- Date validation (expiry > manufacturing)
- Price validation
- Stock tracking
- Calculated fields (profit, stock value)

### 4. Data Persistence
- Add data
- Restart application
- Verify data still exists

## 📚 Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [H2 Database Documentation](https://www.h2database.com/)
- [Spring Data JPA Documentation](https://spring.io/projects/spring-data-jpa)

## 🆘 Getting Help

If you encounter issues:

1. Check application logs in the console
2. Verify H2 console connectivity
3. Check database file permissions
4. Ensure all dependencies are downloaded
5. Review error messages carefully

---

**Happy Testing! 🎉**