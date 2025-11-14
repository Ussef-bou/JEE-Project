package com.tripplanner.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "activities")
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private double price;
    private String description;

    private LocalDateTime startTime; // Heure de début
    private LocalDateTime endTime;   // Heure de fin
    private boolean requiresGuide;

    // Relation avec Destination
    @ManyToOne
    @JoinColumn(name = "destination_id")
    private Destination destination;

    // Relation avec Event (ex : CAN 2025)
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    @Column(nullable = false)
    private String city;

    // Relation avec Trip
    @ManyToOne
    @JoinColumn(name = "trip_id")
    private Trip trip;

    // --- Constructeurs ---
    public Activity() {}

    public Activity(String name, String category, double price, String description,
                    LocalDateTime startTime, LocalDateTime endTime,Trip trip) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.trip = trip;

    }

    // --- Getters & Setters ---
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }


    public double getEstimatedCost(long dureeJours) {
        if (dureeJours <= 0) dureeJours = 1;
        return this.price * dureeJours;
    }

    public Destination getDestination() { return destination; }
    public void setDestination(Destination destination) { this.destination = destination; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }

    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}
