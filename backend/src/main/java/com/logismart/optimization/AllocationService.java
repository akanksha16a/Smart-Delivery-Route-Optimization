package com.logismart.optimization;
import java.util.*;import org.springframework.stereotype.Service;
@Service
public class AllocationService {
 public OptimizationResponse optimize(List<Order> orders,List<Vehicle> vehicles){
  Map<String,Double> remaining=new HashMap<>();for(Vehicle v:vehicles)remaining.put(v.id(),v.maxMinutes());
  List<Order> sorted=new ArrayList<>(orders);sorted.sort(Comparator.comparingInt((Order o)->rank(o.priority())).thenComparingDouble(Order::distance));
  List<Assignment> result=new ArrayList<>();double distance=0,cost=0;
  for(Order o:sorted){
   double trip=o.baselineTime(); // use supplied travel-time estimate consistently as a conservative working-time budget
   List<Vehicle> candidates=vehicles.stream().filter(v->v.availability().equalsIgnoreCase("Available")&&v.hub().equalsIgnoreCase(o.hub())&&v.type().equalsIgnoreCase(o.vehicleType())&&v.capacity()>=o.weight()&&remaining.get(v.id())>=trip).sorted(Comparator.comparingDouble(Vehicle::costPerKm).thenComparing(Vehicle::id)).toList();
   if(candidates.isEmpty()){String why=reason(o,vehicles,remaining,trip);result.add(new Assignment(o.id(),"",o.hub(),o.zone(),o.priority(),0,trip,0,"UNALLOCATED",why));continue;}
   Vehicle v=candidates.get(0);remaining.put(v.id(),remaining.get(v.id())-trip);
   double d=o.distance();double c=d*v.costPerKm();distance+=d;cost+=c;
   result.add(new Assignment(o.id(),v.id(),o.hub(),o.zone(),o.priority(),d,trip,c,"ASSIGNED",""));
  }
  int assigned=(int)result.stream().filter(a->a.status().equals("ASSIGNED")).count();
  double base=orders.stream().mapToDouble(Order::baselineDistance).sum();
  double ontime=orders.stream().filter(o->o.status().equalsIgnoreCase("On Time")).count()*100.0/Math.max(1,orders.size());
  double delay=orders.stream().mapToDouble(Order::delay).average().orElse(0);
  return new OptimizationResponse(orders.size(),assigned,orders.size()-assigned,assigned*100.0/Math.max(1,orders.size()),base,distance,cost,ontime,delay,result,List.of());
 }
 private int rank(String p){return switch(p.toLowerCase()){case "high"->0;case "medium"->1;default->2;};}
 private String reason(Order o,List<Vehicle> vs,Map<String,Double> rem,double trip){
  List<Vehicle> hub=vs.stream().filter(v->v.hub().equalsIgnoreCase(o.hub())).toList();
  if(hub.isEmpty())return "No vehicle registered at origin hub";
  List<Vehicle> type=hub.stream().filter(v->v.type().equalsIgnoreCase(o.vehicleType())).toList();
  if(type.isEmpty())return "No matching vehicle type at origin hub";
  if(type.stream().noneMatch(v->v.availability().equalsIgnoreCase("Available")))return "Matching vehicles are unavailable or under maintenance";
  if(type.stream().noneMatch(v->v.capacity()>=o.weight()))return "Package weight exceeds compatible vehicle capacity";
  return "Insufficient remaining vehicle working minutes";
 }
}
