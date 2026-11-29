package com.ps024.record;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "maintenance_records", schema = "record")
public class MaintenanceRecord {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String vehicleNumber;

  private String serviceDescription;

  private String serviceDate;

  private String remarks;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getVehicleNumber() { return vehicleNumber; }
  public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
  public String getServiceDescription() { return serviceDescription; }
  public void setServiceDescription(String serviceDescription) { this.serviceDescription = serviceDescription; }
  public String getServiceDate() { return serviceDate; }
  public void setServiceDate(String serviceDate) { this.serviceDate = serviceDate; }
  public String getRemarks() { return remarks; }
  public void setRemarks(String remarks) { this.remarks = remarks; }
}
