# Input field to module mapping

| Source | Fields | Module / use |
|---|---|---|
| Delivery Orders | Order_ID | CSV validation, assignment identity, persisted order input |
| Delivery Orders | Origin_Hub | Vehicle hub compatibility |
| Delivery Orders | Destination_Zone | Assignment display and future graph routing |
| Delivery Orders | Distance_Km | Optimized assigned-distance KPI |
| Delivery Orders | Package_Weight_Kg | Vehicle payload capacity check |
| Delivery Orders | Priority | Priority ordering |
| Delivery Orders | Required_Vehicle_Type | Vehicle compatibility |
| Delivery Orders | Service_Time_Min | Source operational attribute; available for richer route-time model |
| Delivery Orders | Existing_Planned_Distance_Km | Baseline distance KPI |
| Delivery Orders | Existing_Estimated_Time_Min | Current heuristic's cumulative working-time budget |
| Delivery Orders | Delay_Min, Delivery_Status | Baseline delay and on-time KPIs |
| Vehicle Master | Vehicle_ID | Vehicle identity and persisted snapshot |
| Vehicle Master | Hub, Vehicle_Type | Compatibility |
| Vehicle Master | Capacity_Kg | Payload constraint |
| Vehicle Master | Cost_per_Km_INR | Estimated optimized cost |
| Vehicle Master | Availability | Availability constraint |
| Vehicle Master | Max_Working_Minutes | Cumulative daily work budget |
| Zone Distance Matrix | From / To and location columns | Weighted graph input for future shortest-path routing; not used by current MVP's trip distance calculation |
