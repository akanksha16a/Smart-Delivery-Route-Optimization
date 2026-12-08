# Smart Delivery Route and Resource Optimization System

**Project ID:** MSDS-MINOR-OPT-001  
**Client:** LogiSmart India (academic/anonymised case)  
**Stack:** Java 17 + Spring Boot, React + Vite, MySQL 8, MySQL Workbench

## 1. Project overview
A batch-processing prototype for delivery orders across four hubs and eight destination zones. It validates CSV data, assigns orders to compatible available vehicles using a deterministic greedy heuristic, calculates comparable baseline/optimized indicators, displays assignments in React and stores optimization runs in MySQL.

## 2. Repository structure
```text
Smart_Delivery_Route_Optimization/
├── frontend/                 # React UI, Vite, responsive dashboard
├── backend/                  # Java 17 / Spring Boot REST API
│   ├── src/main/java/...     # CSV loader, allocator, controller, persistence
│   └── src/test/...          # JUnit test
├── database/schema.sql       # MySQL tables
├── data/                     # supplied datasets and normalized CSVs
├── docs/                     # Windows setup, architecture, tests, run notes
├── Completed_Project_Workbook.docx
└── README.md
```

## 3. Dataset and baseline
The primary operational source is `data/Competitor_Beta_Source.xlsx`. Normalized CSVs are supplied:
- `data/delivery_orders.csv` — 1,800 rows
- `data/vehicle_master.csv` — 52 vehicles
- `data/zone_distance_matrix.csv` — 12 × 12 location matrix

The Client Data Set workbook supplies the data dictionary/formula guidance. The Alpha PDF is a development guide, not a separate operational data table. The Sample Student Data Analysis Template has been populated and saved as `data/Completed_Student_Analysis_Template.xlsx`.

Calculated baseline (all 1,800 orders, no filters):
- Planned distance = **77,598.98 km**
- On Time = **1,222 / 1,800 = 67.89%**
- Average `Delay_Min` = **8.7575 minutes** (8.76 rounded)

## 4. Optimization method and assumptions
1. Sort orders by priority: High, Medium, Low; tie-break by `Distance_Km` ascending.
2. For each order, consider vehicles at the same origin hub with matching required type, `Availability=Available`, capacity >= package weight, and remaining working minutes >= `Existing_Estimated_Time_Min`.
3. Choose the feasible vehicle with the lowest `Cost_per_Km_INR`; vehicle ID is the deterministic tie-break.
4. Subtract the supplied estimated trip time from that vehicle's remaining daily minutes.
5. If no vehicle is feasible, keep the order in the output as `UNALLOCATED` with an explicit reason.

This is a greedy resource-allocation heuristic, not an exact Vehicle Routing Problem (VRP) solver. The prototype uses order `Distance_Km` as optimized trip distance and `Existing_Estimated_Time_Min` as the working-time budget. It does not construct multi-stop tours from the matrix; the 12×12 matrix is retained for a future graph/shortest-path extension.

**Scope warning:** optimized distance sums assigned orders only. Compare it with the full baseline only alongside the allocation rate; otherwise a lower distance could simply reflect fewer deliveries served. Baseline estimated cost is not reported because the supplied order file does not identify the vehicle used for each historical order. Optimized estimated cost is `sum(Distance_Km × assigned vehicle Cost_per_Km_INR)`.

## 5. Run locally (Windows)
See [`docs/WINDOWS_SETUP.md`](docs/WINDOWS_SETUP.md) for full installation and configuration. Quick start:
1. Install JDK 17, Maven 3.9+, Node.js 20 LTS, MySQL Server 8 and MySQL Workbench.
2. Create database `logismart` and run `database/schema.sql` in Workbench.
3. Start backend from `backend`: `mvn spring-boot:run`.
4. Start frontend from `frontend`: `npm install`, then `npm run dev`.
5. Open `http://localhost:5173`; upload `delivery_orders.csv` and `vehicle_master.csv` from `data/`.
6. The backend persists each run and assignments to MySQL. Confirm with the Workbench queries in the Windows guide.

API:
- `GET http://localhost:8080/api/health`
- `POST http://localhost:8080/api/optimize` multipart form fields `orders` and `vehicles` (CSV files).

## 6. Tests and evidence
- Backend unit test: `cd backend; mvn test`
- Manual test scenarios: [`docs/TEST_PLAN.md`](docs/TEST_PLAN.md)
- Architecture and API: [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md)
- Actual optimization output: run the app and save the exported CSV plus screenshots. The supplied workbook intentionally marks optimized run figures as requiring an actual execution; no fabricated improvement is claimed.

## 7. Known limitations
Static batch data, no GPS/live traffic, one-day working-minute budget, greedy non-global-optimum allocation, no exact route sequencing or real-time rescheduling. See Windows guide and workbook for assumptions and future enhancements.

## 8. GitHub publishing
Follow [`docs/GITHUB_PUBLISHING.md`](docs/GITHUB_PUBLISHING.md). Do not commit passwords, `.env`, build output, IDE metadata or personal credentials. Fill in student identity fields in the workbook before submission.
