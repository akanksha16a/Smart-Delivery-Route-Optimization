# Optimization run evidence

No optimized KPI values are pre-populated because they must be captured from an actual execution of the Java application.

After starting MySQL, backend and frontend:
1. Upload `data/delivery_orders.csv` and `data/vehicle_master.csv`.
2. Save a screenshot of the dashboard KPI panel.
3. Export the full `optimization_results.csv`.
4. Record:
   - Total orders = response `totalOrders`
   - Assigned / unallocated = `assignedOrders` / `unallocatedOrders`
   - Allocation rate = `allocationRatePct`
   - Baseline distance = `baselineDistanceKm`
   - Optimized distance = `optimizedDistanceKm`
   - Estimated cost = `estimatedCostInr`
5. Compare baseline and optimized distance carefully: optimized distance includes allocated orders only. Always state allocation rate next to it.
6. Store screenshot and exported CSV in a submission evidence folder and update Activity 9 in the workbook.

## Baseline independently calculated from the supplied Beta file
- Orders: 1,800
- Baseline planned distance: 77,598.98 km
- On-time: 1,222 / 1,800 = 67.89%
- Average delay: 8.7575 minutes

Baseline estimated cost cannot be calculated reliably because the source order rows do not identify which vehicle served each historical order.
