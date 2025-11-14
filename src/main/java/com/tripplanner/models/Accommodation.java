package com.tripplanner.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "accommodations")
public class Accommodation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String type;

    private double price;

    private String address;

    private int stars;

    private LocalDate checkIn;

    private LocalDate checkOut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_id")
    private Destination destination;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id")
    private Trip trip;

    // --- Constructeurs ---

    // ✅ Obligatoire pour Hibernate
    public Accommodation() {
    }

    // ✅ Constructeur complet
    public Accommodation(String name, String type, double price, String address, int stars, LocalDate checkIn, LocalDate checkOut) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.address = address;
        this.stars = stars;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    // ✅ Constructeur simplifié (celui utilisé dans AccommodationService)
    public Accommodation(String name, String type, double price, String address) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.address = address;
    }

    // --- Getters et Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getStars() {
        return stars;
    }

    public void setStars(int stars) {
        this.stars = stars;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDate checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDate checkOut) {
        this.checkOut = checkOut;
    }

    public Destination getDestination() {
        return destination;
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }
    public double getEstimatedCost(long dureeJours) {
        if (dureeJours <= 0) dureeJours = 1;
        return this.price * dureeJours;
    }


    // --- Méthode utilitaire ---
    @Override
    public String toString() {
        return "Accommodation{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", price=" + price +
                ", address='" + address + '\'' +
                ", stars=" + stars +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut +
                '}';
    }


}
