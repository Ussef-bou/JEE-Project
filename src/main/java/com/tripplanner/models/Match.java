package com.tripplanner.models;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "matches")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String teamA;
    private String teamB;

    @ManyToOne
    @JoinColumn(name = "stade_id")
    private Stade stade;

    private LocalDate date;
    private LocalTime time;

    private String tournament;

    @ManyToOne
    @JoinColumn(name = "trip_id")
    private Trip trip;

    public Match() {}


    public Match(String teamA, String teamB, Stade stade, LocalDate date,
                 LocalTime time, String tournament, Trip trip) {
        this.teamA = teamA;
        this.teamB = teamB;
        this.stade = stade;
        this.date = date;
        this.time = time;
        this.tournament = tournament;
        this.trip = trip;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTeamA() { return teamA; }
    public void setTeamA(String teamA) { this.teamA = teamA; }

    public String getTeamB() { return teamB; }
    public void setTeamB(String teamB) { this.teamB = teamB; }

    public Stade getStade() { return stade; }
    public void setStade(Stade stade) { this.stade = stade; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public String getCity() {
        return (stade != null) ? stade.getVille() : "Ville inconnue";
    }

    public void setTournament(String tournament) { this.tournament = tournament; }
    public String getTournament() { return tournament; }

    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
}
