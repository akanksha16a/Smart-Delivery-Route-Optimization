# Test plan and execution record

**Execution status at package creation: NOT RUN** (run the app and update this file with actual results).

| ID | Scenario | Expected result | Execution |
|---|---|---|---|
| T01 | Available vehicle; same hub/type; weight and time fit | Assigned to compatible vehicle | Not run |
| T02 | All matching vehicles under Maintenance | Unallocated with unavailable reason | Not run |
| T03 | Order exceeds all compatible vehicle capacities | Unallocated with capacity reason | Not run |
| T04 | Non-numeric Distance_Km | HTTP 400 with row-specific error | Not run |
| T05 | Duplicate Order_ID | HTTP 400 duplicate ID error | Not run |
| T06 | No vehicle at origin hub or required type | Unallocated with compatibility reason | Not run |
| T07 | Trip estimate exceeds remaining daily minutes | Unallocated with working-time reason | Not run |
| T08 | Empty/missing CSV | HTTP 400 clear message | Not run |
| T09 | Successful optimization and DB write | Run and all assignment rows persisted | Not run |
| T10 | Export CSV | Complete result rows exported | Not run |

## Defect log template
| Defect ID | Test ID | Steps/input | Expected | Actual | Severity | Fix/build | Retest | Evidence |
|---|---|---|---|---|---|---|---|---|
| D-001 |  |  |  |  |  |  |  |  |

## Algorithm validation
The included JUnit test uses a small fixture with one 18 kg Bike: a 5 kg order should be assigned and a 25 kg order should be rejected for capacity. Run `mvn test` from `backend`; capture the Maven test summary as evidence.
