package com.ps024.booking;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bookings", schema = "booking")
public class Booking {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String vehicleNumber;

  private String customerName;

  private String serviceDate;

  private String status;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getVehicleNumber() { return vehicleNumber; }
  public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
  public String getCustomerName() { return customerName; }
  public void setCustomerName(String customerName) { this.customerName = customerName; }
  public String getServiceDate() { return serviceDate; }
  public void setServiceDate(String serviceDate) { this.serviceDate = serviceDate; }
  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }
}
