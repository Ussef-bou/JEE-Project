package com.tripplanner.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transportations")
public class Transportation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String departure;
    private String arrival;
    private double price;
    private String company;

    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    @Column(nullable = false)
    private String city;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id")
    private Trip trip;


    public Transportation() {}

    public Transportation(String type, String company, double price,
                          String departure, String arrival,
                          LocalDateTime departureTime, LocalDateTime arrivalTime,
                          Trip trip, String city) {
        this.type = type;
        this.company = company;
        this.price = price;
        this.departure = departure;
        this.arrival = arrival;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.trip = trip;
        this.city = city;
    }




    public Long getId() { return id; }
    public String getType() { return type; }
    public String getDeparture() { return departure; }
    public String getArrival() { return arrival; }
    public double getPrice() { return price; }
    public void setDepartureTime(String departureTime) {
        this.departureTime = LocalDateTime.parse(departureTime);
    }
    public LocalDateTime getDepartureTime() { return departureTime; }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }
    public double getEstimatedCost(long dureeJours) {
        if (dureeJours <= 0) dureeJours = 1;
        return this.price * dureeJours;
    }


    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = LocalDateTime.parse(arrivalTime);
    }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public Trip getTrip() { return trip; }

    public void setId(Long id) { this.id = id; }
    public void setType(String type) { this.type = type; }
    public void setDeparture(String departure) { this.departure = departure; }
    public void setArrival(String arrival) { this.arrival = arrival; }
    public void setPrice(double price) { this.price = price; }

    public void setTrip(Trip trip) { this.trip = trip; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
}
