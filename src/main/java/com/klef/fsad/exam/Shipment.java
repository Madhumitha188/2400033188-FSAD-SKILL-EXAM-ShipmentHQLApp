package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "shipment_table")
public class Shipment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shipment_id")
    private int id;
    
    @Column(name = "shipment_name", nullable = false, length = 100)
    private String name;
    
    @Column(name = "shipment_date")
    @Temporal(TemporalType.DATE)
    private Date date;
    
    @Column(name = "shipment_status", length = 50)
    private String status;
    
    @Column(name = "shipment_from", length = 100)
    private String fromLocation;
    
    @Column(name = "shipment_to", length = 100)
    private String toLocation;
    
    // Default constructor
    public Shipment() {}
    
    // Parameterized constructor
    public Shipment(String name, Date date, String status, String fromLocation, String toLocation) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.fromLocation = fromLocation;
        this.toLocation = toLocation;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Date getDate() {
        return date;
    }
    
    public void setDate(Date date) {
        this.date = date;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getFromLocation() {
        return fromLocation;
    }
    
    public void setFromLocation(String fromLocation) {
        this.fromLocation = fromLocation;
    }
    
    public String getToLocation() {
        return toLocation;
    }
    
    public void setToLocation(String toLocation) {
        this.toLocation = toLocation;
    }
    
    @Override
    public String toString() {
        return "Shipment [id=" + id + ", name=" + name + ", date=" + date + 
               ", status=" + status + ", from=" + fromLocation + ", to=" + toLocation + "]";
    }
}