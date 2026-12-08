package com.logismart.optimization;
import java.util.*;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import org.springframework.web.multipart.MultipartFile;
@RestController @RequestMapping("/api")
public class OptimizationController {
 private final CsvDataLoader loader;private final AllocationService allocator;private final RunPersistenceService persistence;
 public OptimizationController(CsvDataLoader l,AllocationService a,RunPersistenceService p){loader=l;allocator=a;persistence=p;}
 @GetMapping("/health") public Map<String,String> health(){return Map.of("status","UP","service","LogiSmart Delivery Optimizer");}
 @PostMapping(value="/optimize",consumes=MediaType.MULTIPART_FORM_DATA_VALUE)
 public OptimizationResponse optimize(@RequestPart("orders") MultipartFile orders,@RequestPart("vehicles") MultipartFile vehicles)throws Exception{
  List<Order> o=loader.orders(orders);List<Vehicle> v=loader.vehicles(vehicles);
  if(o.isEmpty())throw new IllegalArgumentException("No delivery orders found");
  if(v.isEmpty())throw new IllegalArgumentException("No vehicles found");
  OptimizationResponse response=allocator.optimize(o,v);persistence.save(response,o,v);return response;
 }
 @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<Map<String,String>> badRequest(IllegalArgumentException e){return ResponseEntity.badRequest().body(Map.of("error",e.getMessage()));}
}
