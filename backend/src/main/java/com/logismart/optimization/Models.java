package com.logismart.optimization;
import java.util.*;
record Order(String id,String hub,String zone,double distance,double weight,String priority,String vehicleType,double service,double baselineDistance,double baselineTime,double delay,String status){}
record Vehicle(String id,String hub,String type,double capacity,double costPerKm,String availability,double maxMinutes){}
record Assignment(String orderId,String vehicleId,String hub,String zone,String priority,double distanceKm,double tripMinutes,double estimatedCostInr,String status,String reason){}
record OptimizationResponse(int totalOrders,int assignedOrders,int unallocatedOrders,double allocationRatePct,double baselineDistanceKm,double optimizedDistanceKm,double estimatedCostInr,double onTimeRatePct,double averageDelayMin,List<Assignment> assignments,List<String> validationErrors){}
