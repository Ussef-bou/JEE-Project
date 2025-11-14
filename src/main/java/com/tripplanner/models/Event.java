package com.tripplanner.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String type;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    private String venue;
    private double price;
    private String description;

    @ManyToOne
    @JoinColumn(name = "trip_id")
    private Trip trip; // optionnel pour admin

    @ManyToOne
    @JoinColumn(name = "destination_id", nullable = false)
    private Destination destination; // obligatoire pour tout événement/match

    public Event() {}

    public Event(String name, String type, LocalDateTime startTime, LocalDateTime endTime,
                 String venue, double price, String description, Destination destination, Trip trip) {
        this.name = name;
        this.type = type;
        this.startTime = startTime;
        this.endTime = endTime;
        this.venue = venue;
        this.price = price;
        this.description = description;
        this.destination = destination;
        this.trip = trip;
    }

    // Getters / Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public Destination getDestination() { return destination; }
    public void setDestination(Destination destination) { this.destination = destination; }

    public double getEstimatedCost(int number) { return (number <= 0 ? 1 : number) * price; }
}
