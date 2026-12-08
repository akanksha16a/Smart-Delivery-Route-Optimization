package com.logismart.optimization;
import java.io.*;import java.nio.charset.StandardCharsets;import java.util.*;
import org.apache.commons.csv.*;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
@Component
public class CsvDataLoader {
 List<Map<String,String>> read(MultipartFile f)throws IOException{
  if(f==null||f.isEmpty())throw new IllegalArgumentException("CSV file is missing or empty: "+(f==null?"unknown":f.getOriginalFilename()));
  try(Reader r=new InputStreamReader(f.getInputStream(),StandardCharsets.UTF_8);
      CSVParser p=CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).setTrim(true).build().parse(r)){
   if(p.getHeaderMap()==null||p.getHeaderMap().isEmpty())throw new IllegalArgumentException("CSV header row is missing");
   List<Map<String,String>> out=new ArrayList<>();for(CSVRecord row:p)out.add(row.toMap());return out;
  }
 }
 List<Order> orders(MultipartFile f)throws IOException{
  List<Order> out=new ArrayList<>();Set<String> ids=new HashSet<>();int row=1;
  for(var m:read(f)){row++;try{
   String id=req(m,"Order_ID");if(!ids.add(id))throw new IllegalArgumentException("Duplicate Order_ID "+id);
   out.add(new Order(id,req(m,"Origin_Hub"),req(m,"Destination_Zone"),num(m,"Distance_Km"),num(m,"Package_Weight_Kg"),req(m,"Priority"),req(m,"Required_Vehicle_Type"),num(m,"Service_Time_Min"),num(m,"Existing_Planned_Distance_Km"),num(m,"Existing_Estimated_Time_Min"),num(m,"Delay_Min"),req(m,"Delivery_Status")));
  }catch(Exception e){throw new IllegalArgumentException("Orders CSV row "+row+": "+e.getMessage());}}
  return out;
 }
 List<Vehicle> vehicles(MultipartFile f)throws IOException{
  List<Vehicle> out=new ArrayList<>();Set<String> ids=new HashSet<>();int row=1;
  for(var m:read(f)){row++;try{
   String id=req(m,"Vehicle_ID");if(!ids.add(id))throw new IllegalArgumentException("Duplicate Vehicle_ID "+id);
   out.add(new Vehicle(id,req(m,"Hub"),req(m,"Vehicle_Type"),num(m,"Capacity_Kg"),num(m,"Cost_per_Km_INR"),req(m,"Availability"),num(m,"Max_Working_Minutes")));
  }catch(Exception e){throw new IllegalArgumentException("Vehicles CSV row "+row+": "+e.getMessage());}}
  return out;
 }
 private String req(Map<String,String> m,String k){String v=m.get(k);if(v==null||v.isBlank())throw new IllegalArgumentException("Missing "+k);return v;}
 private double num(Map<String,String> m,String k){double v=Double.parseDouble(req(m,k));if(!Double.isFinite(v)||v<0)throw new IllegalArgumentException(k+" must be finite and >= 0");return v;}
}
