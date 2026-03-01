package org.hartford.springbootjpa.model;

import jakarta.persistence.*;

import java.sql.Date;
import java.time.LocalDate;

@Entity
@Table(name = "trips")
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String destination;

    private double budget;

    private Date travelStartDate;
    private Date travelEndDate;

    private String travelType;   // SOLO, FAMILY, ADVENTURE

    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public Date getTravelStartDate() {
        return travelStartDate;
    }

    public void setTravelStartDate(Date travelStartDate) {
        this.travelStartDate = travelStartDate;
    }

    public Date getTravelEndDate() {
        return travelEndDate;
    }

    public void setTravelEndDate(Date travelEndDate) {
        this.travelEndDate = travelEndDate;
    }

    public String getTravelType() {
        return travelType;
    }

    public void setTravelType(String travelType) {
        this.travelType = travelType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Trip(Long id, String destination, double budget, Date travelStartDate, Date travelEndDate, String travelType, String status) {
        this.id = id;
        this.destination = destination;
        this.budget = budget;
        this.travelStartDate = travelStartDate;
        this.travelEndDate = travelEndDate;
        this.travelType = travelType;
        this.status = status;
    }

    public Trip() {
    }

    public Trip(String status, String travelType, Date travelEndDate, Date travelStartDate, double budget, String destination) {
        this.status = status;
        this.travelType = travelType;
        this.travelEndDate = travelEndDate;
        this.travelStartDate = travelStartDate;
        this.budget = budget;
        this.destination = destination;
    }
}
