# Architecture and API

## Logical flow
```text
React/Vite browser (5173)
  └─ multipart POST /api/optimize
       └─ Spring Boot REST Controller (8080)
            ├─ CsvDataLoader → CSV parsing and row validation
            ├─ AllocationService → priority ordering and compatible vehicle selection
            ├─ RunPersistenceService → JDBC transaction
            └─ MySQL 8 (logismart)
                 ├─ optimization_run
                 └─ delivery_assignment
```

## Main modules
- `Order`, `Vehicle`, `Assignment`, `OptimizationResponse`: immutable Java records.
- `CsvDataLoader`: parses CSV and checks required fields, numeric values and duplicate identifiers.
- `AllocationService`: priority-first greedy allocation, constraint checks, estimated cost and baseline KPI calculation.
- `OptimizationController`: HTTP boundary and error response.
- `RunPersistenceService`: saves one run, the parsed order/vehicle input snapshots and complete assignment/unallocated detail in one transaction.

## REST endpoints
### GET `/api/health`
Returns a small service health response.

### POST `/api/optimize`
Content type: `multipart/form-data`
- `orders`: CSV with Delivery Orders headers
- `vehicles`: CSV with Vehicle Master headers

Returns totals, baseline planned distance, optimized assigned distance, estimated cost, allocation rate, baseline on-time rate and average delay, plus assignment records. Invalid CSV input returns HTTP 400 with a readable `error`.

## Database
`database/schema.sql` creates `optimization_run` and `delivery_assignment`. The API saves the summary and every order's assigned/unallocated result. The DB is not used as the raw CSV upload archive.

## Cloud-native notes
Frontend, API and database are separate components started independently during local development: Vite serves the React UI, Spring Boot exposes the REST API, and MySQL Server stores persistent data. This submission intentionally does not include Dockerfiles, Docker Compose or container-based startup; configure each component directly on Windows using `docs/WINDOWS_SETUP.md`. The API is stateless between requests while MySQL is the durable store. For a future hosted deployment, add TLS, authentication, secrets management, backups, observability, request limits and deployment health checks.
