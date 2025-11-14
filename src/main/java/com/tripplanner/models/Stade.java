package com.tripplanner.models;

import jakarta.persistence.*;

@Entity
@Table(name = "stade")
public class Stade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String ville;
    private int capacite;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    public Stade() {}

    public Stade(String nom, String ville, int capacite, Event event) {
        this.nom = nom;
        this.ville = ville;
        this.capacite = capacite;
        this.event = event;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) { this.capacite = capacite; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }
}
