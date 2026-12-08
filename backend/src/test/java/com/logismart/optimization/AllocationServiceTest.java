package com.logismart.optimization;
import org.junit.jupiter.api.Test;import java.util.*;import static org.junit.jupiter.api.Assertions.*;
class AllocationServiceTest {
 @Test void assignsCompatibleVehicleAndReportsInfeasibleOrder(){
  var svc=new AllocationService();
  var orders=List.of(new Order("O1","North Hub","Zone A",10,5,"High","Bike",10,12,30,0,"On Time"),
    new Order("O2","North Hub","Zone B",15,25,"Low","Bike",10,15,30,2,"Delayed"));
  var vehicles=List.of(new Vehicle("V1","North Hub","Bike",18,5.5,"Available",480));
  var r=svc.optimize(orders,vehicles);
  assertEquals(1,r.assignedOrders());assertEquals("ASSIGNED",r.assignments().stream().filter(a->a.orderId().equals("O1")).findFirst().orElseThrow().status());
  assertEquals("UNALLOCATED",r.assignments().stream().filter(a->a.orderId().equals("O2")).findFirst().orElseThrow().status());
 }
}
