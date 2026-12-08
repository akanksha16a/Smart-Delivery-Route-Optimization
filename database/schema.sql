CREATE DATABASE IF NOT EXISTS logismart;
USE logismart;
CREATE TABLE IF NOT EXISTS optimization_run (
  run_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  total_orders INT NOT NULL,
  assigned_orders INT NOT NULL,
  unallocated_orders INT NOT NULL,
  baseline_distance_km DECIMAL(12,2) NOT NULL,
  optimized_distance_km DECIMAL(12,2) NOT NULL,
  estimated_cost_inr DECIMAL(14,2) NOT NULL,
  allocation_rate_pct DECIMAL(6,2) NOT NULL
);
CREATE TABLE IF NOT EXISTS order_input (
  input_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  run_id BIGINT NOT NULL,
  order_id VARCHAR(40) NOT NULL,
  origin_hub VARCHAR(80) NOT NULL,
  destination_zone VARCHAR(40) NOT NULL,
  distance_km DECIMAL(10,2) NOT NULL,
  package_weight_kg DECIMAL(10,2) NOT NULL,
  priority VARCHAR(20) NOT NULL,
  required_vehicle_type VARCHAR(40) NOT NULL,
  service_time_min DECIMAL(10,2) NOT NULL,
  baseline_distance_km DECIMAL(10,2) NOT NULL,
  baseline_time_min DECIMAL(10,2) NOT NULL,
  delay_min DECIMAL(10,2) NOT NULL,
  delivery_status VARCHAR(30) NOT NULL,
  CONSTRAINT fk_order_run FOREIGN KEY (run_id) REFERENCES optimization_run(run_id),
  INDEX idx_order_run(run_id),
  INDEX idx_order_id(order_id)
);
CREATE TABLE IF NOT EXISTS vehicle_input (
  input_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  run_id BIGINT NOT NULL,
  vehicle_id VARCHAR(40) NOT NULL,
  hub VARCHAR(80) NOT NULL,
  vehicle_type VARCHAR(40) NOT NULL,
  capacity_kg DECIMAL(10,2) NOT NULL,
  cost_per_km_inr DECIMAL(10,2) NOT NULL,
  availability VARCHAR(30) NOT NULL,
  max_working_minutes DECIMAL(10,2) NOT NULL,
  CONSTRAINT fk_vehicle_run FOREIGN KEY (run_id) REFERENCES optimization_run(run_id),
  INDEX idx_vehicle_run(run_id),
  INDEX idx_vehicle_id(vehicle_id)
);
CREATE TABLE IF NOT EXISTS delivery_assignment (
  assignment_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  run_id BIGINT NOT NULL,
  order_id VARCHAR(40) NOT NULL,
  vehicle_id VARCHAR(40),
  origin_hub VARCHAR(80) NOT NULL,
  destination_zone VARCHAR(40) NOT NULL,
  priority VARCHAR(20) NOT NULL,
  distance_km DECIMAL(10,2) NOT NULL DEFAULT 0,
  trip_minutes DECIMAL(10,2) NOT NULL DEFAULT 0,
  estimated_cost_inr DECIMAL(12,2) NOT NULL DEFAULT 0,
  assignment_status VARCHAR(20) NOT NULL,
  reason VARCHAR(255),
  CONSTRAINT fk_assignment_run FOREIGN KEY (run_id) REFERENCES optimization_run(run_id),
  INDEX idx_assignment_order(order_id),
  INDEX idx_assignment_status(assignment_status)
);
