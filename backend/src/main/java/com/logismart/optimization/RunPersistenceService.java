package com.logismart.optimization;
import org.springframework.jdbc.core.JdbcTemplate;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
@Service
public class RunPersistenceService {
 private final JdbcTemplate jdbc;
 public RunPersistenceService(JdbcTemplate jdbc){this.jdbc=jdbc;}
 @Transactional
 public void save(OptimizationResponse r,java.util.List<Order> orders,java.util.List<Vehicle> vehicles){
  jdbc.update("INSERT INTO optimization_run(total_orders,assigned_orders,unallocated_orders,baseline_distance_km,optimized_distance_km,estimated_cost_inr,allocation_rate_pct) VALUES(?,?,?,?,?,?,?)",
   r.totalOrders(),r.assignedOrders(),r.unallocatedOrders(),r.baselineDistanceKm(),r.optimizedDistanceKm(),r.estimatedCostInr(),r.allocationRatePct());
  Long runId=jdbc.queryForObject("SELECT LAST_INSERT_ID()",Long.class);
  for(Order o:orders)jdbc.update("INSERT INTO order_input(run_id,order_id,origin_hub,destination_zone,distance_km,package_weight_kg,priority,required_vehicle_type,service_time_min,baseline_distance_km,baseline_time_min,delay_min,delivery_status) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)",
   runId,o.id(),o.hub(),o.zone(),o.distance(),o.weight(),o.priority(),o.vehicleType(),o.service(),o.baselineDistance(),o.baselineTime(),o.delay(),o.status());
  for(Vehicle v:vehicles)jdbc.update("INSERT INTO vehicle_input(run_id,vehicle_id,hub,vehicle_type,capacity_kg,cost_per_km_inr,availability,max_working_minutes) VALUES(?,?,?,?,?,?,?,?)",
   runId,v.id(),v.hub(),v.type(),v.capacity(),v.costPerKm(),v.availability(),v.maxMinutes());
  for(Assignment a:r.assignments())jdbc.update("INSERT INTO delivery_assignment(run_id,order_id,vehicle_id,origin_hub,destination_zone,priority,distance_km,trip_minutes,estimated_cost_inr,assignment_status,reason) VALUES(?,?,?,?,?,?,?,?,?,?,?)",
   runId,a.orderId(),a.vehicleId().isBlank()?null:a.vehicleId(),a.hub(),a.zone(),a.priority(),a.distanceKm(),a.tripMinutes(),a.estimatedCostInr(),a.status(),a.reason());
 }
}
