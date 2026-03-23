# How to Run Without Installing Maven

## ✅ Using Maven Wrapper (Recommended)

I've added Maven Wrapper to the project. You can now run the application **WITHOUT installing Maven**!

### For macOS/Linux:

```bash
# Navigate to project directory
cd /Users/c2096299/Documents/learningProjects/chemist-shop-management

# Run the application (Maven Wrapper will auto-download Maven)
./mvnw spring-boot:run
```

### For Windows:

```cmd
# Navigate to project directory
cd C:\path\to\chemist-shop-management

# Run the application
mvnw.cmd spring-boot:run
```

### First Run:
The first time you run `./mvnw`, it will:
1. Download Maven automatically (one-time only)
2. Download all project dependencies
3. Compile the code
4. Start the application

This may take 2-5 minutes on first run. Subsequent runs will be much faster!

---

## 🎯 Alternative: Using IDE (No Maven Installation Required)

### Option 1: IntelliJ IDEA

1. **Open Project**:
   - File → Open → Select project folder
   - IntelliJ will detect it's a Maven project

2. **Wait for Dependencies**:
   - IntelliJ will automatically download dependencies
   - Wait for indexing to complete

3. **Run Application**:
   - Navigate to [`ChemistShopApplication.java`](src/main/java/com/chemist/ChemistShopApplication.java)
   - Right-click → Run 'ChemistShopApplication'

### Option 2: Eclipse

1. **Import Project**:
   - File → Import → Maven → Existing Maven Projects
   - Select project folder

2. **Wait for Dependencies**:
   - Eclipse will download dependencies automatically

3. **Run Application**:
   - Right-click on [`ChemistShopApplication.java`](src/main/java/com/chemist/ChemistShopApplication.java)
   - Run As → Java Application

### Option 3: VS Code

1. **Install Extensions**:
   - Java Extension Pack
   - Spring Boot Extension Pack

2. **Open Project**:
   - File → Open Folder → Select project

3. **Run Application**:
   - Open [`ChemistShopApplication.java`](src/main/java/com/chemist/ChemistShopApplication.java)
   - Click "Run" above the main method

---

## 🚀 Quick Start Commands

### Using Maven Wrapper (No Maven Installation):

```bash
# Clean and build
./mvnw clean install

# Run application
./mvnw spring-boot:run

# Run tests
./mvnw test

# Package as JAR
./mvnw clean package
```

### After Building JAR:

```bash
# Run the JAR file directly (no Maven needed)
java -jar target/chemist-shop-management-1.0.0.jar
```

---

## ✅ Verify Application is Running

When the application starts successfully, you'll see:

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

Then open your browser and go to: **http://localhost:8080/h2-console**

---

## 🔧 Troubleshooting

### Issue: Permission denied when running ./mvnw

**Solution**:
```bash
chmod +x mvnw
./mvnw spring-boot:run
```

### Issue: Java not found

**Solution**: Install JDK 17 or higher
- Download from: https://adoptium.net/
- Verify: `java -version`

### Issue: Port 8080 already in use

**Solution**: Change port in [`application.properties`](src/main/resources/application.properties):
```properties
server.port=8081
```

---

## 📊 What Happens on First Run?

1. **Maven Wrapper downloads Maven** (one-time, ~10 MB)
2. **Downloads all dependencies** (one-time, ~100 MB):
   - Spring Boot
   - H2 Database
   - Hibernate
   - JavaFX
   - Lombok
3. **Compiles the code**
4. **Creates database** in `./data/` folder
5. **Loads sample data** (5 medicines)
6. **Starts the application**

---

## 💾 Data Persistence Verification

### Test that data persists after restart:

1. **Start the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

2. **Access H2 Console**: http://localhost:8080/h2-console

3. **Add a test medicine**:
   ```sql
   INSERT INTO MEDICINE (barcode, name, expiry_date, mrp, buying_price, selling_price, quantity, is_active)
   VALUES ('TEST123', 'Test Medicine', '2025-12-31', 100, 70, 90, 50, true);
   ```

4. **Stop the application** (Ctrl+C)

5. **Restart the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

6. **Verify data still exists**:
   ```sql
   SELECT * FROM MEDICINE WHERE barcode = 'TEST123';
   ```

✅ The test medicine should still be there!

---

## 🎉 You're All Set!

No Maven installation required. Just run:

```bash
./mvnw spring-boot:run
```

And your application will start with persistent H2 database storage!