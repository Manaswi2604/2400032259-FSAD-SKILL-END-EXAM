package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "transport")
public class Transport {

    @Id
    @Column(name = "transport_id", nullable = false)
    private Integer transportId;

    @Column(nullable = false)
    private String name;

    private LocalDate date;
    private String status;
    private String source;
    private String destination;
    private String type;
    private Integer capacity;
    private String driverName;

    public Transport() {
    }

    public Transport(Integer transportId, String name, LocalDate date, String status, String source,
                     String destination, String type, Integer capacity, String driverName) {
        this.transportId = transportId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.source = source;
        this.destination = destination;
        this.type = type;
        this.capacity = capacity;
        this.driverName = driverName;
    }

    public Integer getTransportId() {
        return transportId;
    }

    public void setTransportId(Integer transportId) {
        this.transportId = transportId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }
}
