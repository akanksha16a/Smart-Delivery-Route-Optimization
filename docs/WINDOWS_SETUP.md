# Windows 10/11 setup and configuration manual

This guide configures the project locally using Java, React, MySQL Server and MySQL Workbench. Commands are shown for PowerShell. Install software from its official website and select the x64 Windows installer unless your device requires otherwise.

## 1. Install prerequisites

### 1.1 Java JDK 17
1. Install a JDK 17 distribution (Temurin 17 or Oracle JDK 17).
2. During installation, enable `JAVA_HOME` configuration if offered.
3. Open a new PowerShell window and verify:
   ```powershell
   java -version
   javac -version
   ```
   The major version must be 17.
4. If Windows cannot find Java: open **Settings → System → About → Advanced system settings → Environment Variables**. Create a System variable `JAVA_HOME` pointing to the JDK folder (example `C:\Program Files\Eclipse Adoptium\jdk-17...`). Edit System `Path` and add `%JAVA_HOME%\bin`. Open a new terminal.

### 1.2 Apache Maven
1. Install Maven 3.9.x and extract it, for example to `C:\Tools\apache-maven-3.9.x`.
2. Create System variable `MAVEN_HOME` pointing to that folder.
3. Add `%MAVEN_HOME%\bin` to System `Path`.
4. Verify `mvn -version`; it should show Maven and Java 17.

### 1.3 Node.js and npm
1. Install Node.js 20 LTS (Windows x64 installer; include npm and add to PATH).
2. Open a new terminal and run `node --version` and `npm --version`. Node 20 or newer LTS is recommended.

### 1.4 MySQL Server and MySQL Workbench
1. Use MySQL Installer for Windows (or separate official installers).
2. Select **MySQL Server 8.0/8.4** and **MySQL Workbench**.
3. Configure MySQL Server as a Windows service, TCP port `3306`, authentication using a strong root password. Keep the password available for local configuration; do not put it in Git.
4. Start the service from Windows Services (`services.msc`) or MySQL Installer.
5. Open Workbench, create a connection: hostname `127.0.0.1`, port `3306`, username `root`, and the password chosen during setup. Test Connection, then save it.

## 2. Extract and inspect the project
1. Extract the ZIP to a short path such as `C:\Projects\Smart_Delivery_Route_Optimization`.
2. Open PowerShell and move to the extracted root:
   ```powershell
   cd C:\Projects\Smart_Delivery_Route_Optimization
   ```
3. Confirm folders `frontend`, `backend`, `database`, `data`, `docs` and `README.md` exist.

## 3. Create database using MySQL Workbench
1. Open Workbench and connect to your local MySQL instance.
2. Choose **File → Open SQL Script**, select `database\schema.sql`.
3. Click the lightning-bolt **Execute** icon (or press Ctrl+Shift+Enter).
4. In the SCHEMAS panel click refresh. Confirm schema `logismart` exists.
5. Expand `logismart → Tables`. It should contain `optimization_run`, `order_input`, `vehicle_input` and `delivery_assignment`.
6. If you prefer SQL manually, run:
   ```sql
   CREATE DATABASE IF NOT EXISTS logismart;
   USE logismart;
   ```
   Then execute the contents of `database/schema.sql` (the script also creates/selects the schema).

## 4. Configure the Java backend
1. Open a new PowerShell window:
   ```powershell
   cd C:\Projects\Smart_Delivery_Route_Optimization\backend
   ```
2. Open `src\main\resources\application.properties`. Default local settings are:
   - port `8080`
   - JDBC URL `jdbc:mysql://localhost:3306/logismart...`
   - user `root`
   - password `root` (development default only)
3. Set the password without editing source control files. In the same PowerShell session:
   ```powershell
   $env:DB_USER = "root"
   $env:DB_PASSWORD = "YOUR_MYSQL_ROOT_PASSWORD"
   $env:DB_URL = "jdbc:mysql://localhost:3306/logismart?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
   ```
   Environment variables override the defaults. Keep this terminal open while running the API.
4. Start Spring Boot:
   ```powershell
   mvn spring-boot:run
   ```
   First run downloads dependencies, so internet access is needed. Wait for the Spring Boot started message.
5. In another PowerShell window test:
   ```powershell
   Invoke-RestMethod http://localhost:8080/api/health
   ```
   Expected response includes `status : UP`.
6. If connection is refused, check the MySQL Windows service, port 3306, DB password and `DB_URL`. If port 8080 is occupied, set `$env:SERVER_PORT="8081"` and update the frontend proxy accordingly (default project uses 8080).

## 5. Configure and run React frontend
1. Open another PowerShell window:
   ```powershell
   cd C:\Projects\Smart_Delivery_Route_Optimization\frontend
   ```
2. Install JavaScript dependencies:
   ```powershell
   npm install
   ```
3. Start Vite:
   ```powershell
   npm run dev
   ```
4. Open the local URL printed by Vite, normally `http://localhost:5173`.
5. Select `data\delivery_orders.csv` for Delivery Orders and `data\vehicle_master.csv` for Vehicle Master. Click **Validate & run optimization**.
6. Results display total/assigned/unallocated counts, allocation rate, baseline and optimized distance, estimated cost and assignment reasons. Click **Export CSV** to download all assignment rows.
7. Keep both backend and frontend terminals running during use.

## 6. Verify saved data in MySQL Workbench
After one successful optimization, open a new SQL tab and execute:
```sql
USE logismart;
SELECT * FROM optimization_run ORDER BY run_id DESC;
SELECT COUNT(*) AS uploaded_orders FROM order_input;\nSELECT COUNT(*) AS uploaded_vehicles FROM vehicle_input;\nSELECT assignment_status, COUNT(*) AS orders
FROM delivery_assignment
GROUP BY assignment_status;
SELECT * FROM delivery_assignment ORDER BY assignment_id DESC LIMIT 20;
```
Each successful run should create one `optimization_run` row and one `delivery_assignment` row per input order. The database records result summaries, parsed order/vehicle snapshots and allocation outcomes; original CSV file bytes are not archived.

## 7. Run tests
From `backend`:
```powershell
mvn test
```
The JUnit test verifies a valid compatible assignment and a payload-infeasible order. Execute the manual scenarios in `docs\TEST_PLAN.md` and record actual Pass/Fail and screenshots; the test plan deliberately starts as NOT RUN.

## 8. Common problems
- **`java` or `mvn` not recognized:** correct `JAVA_HOME`/`MAVEN_HOME`, update PATH and open a new terminal.
- **Unsupported Java version:** ensure `mvn -version` uses JDK 17.
- **npm install errors:** use supported Node LTS, check network/proxy and rerun `npm install`.
- **MySQL access denied:** verify root password; set `DB_PASSWORD` in the same backend terminal.
- **Unknown database:** execute `database\schema.sql` in Workbench and verify schema name.
- **CORS/network error:** start backend on 8080; Vite proxy in `frontend\vite.config.js` targets `http://localhost:8080`.
- **CSV header/row error:** use the provided CSV files and do not rename required headers. UTF-8 CSV is expected.
- **No allocations:** inspect unallocated reasons. The supplied dataset includes constraints and the heuristic may not assign every order.

## 9. Before submission
- Add your name, enrolment number, batch and date to `Completed_Project_Workbook.docx`.
- Run the application and capture genuine screenshots.
- Export `optimization_results.csv` and retain it as evidence.
- Execute manual test cases and update `data\Completed_Student_Analysis_Template.xlsx` actual-result/status cells.
- Record the real run values in the Activity 9 workbook answers; do not copy assumed improvements.
- Verify README and GitHub URL; never upload credentials or `.env`.
