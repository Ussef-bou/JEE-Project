package com.tripplanner.services;

import com.tripplanner.dao.DestinationDAO;
import com.tripplanner.models.Destination;
import com.tripplanner.models.Trip;

import java.util.List;

public class DestinationService {

    private final DestinationDAO destinationDAO = new DestinationDAO();

    // --- Pour l'utilisateur (liée à un Trip) ---
    public Destination addDestination(String city, String country, String description, String category, Trip trip) {
        Destination d = new Destination(city, country, description, category, trip);
        destinationDAO.save(d);
        return d;
    }

    public List<Destination> getDestinationsByTrip(Long tripId) {
        return destinationDAO.findByTrip(tripId);
    }

    // --- Pour l’admin (sans Trip) ---
    public Destination createGlobalDestination(String city, String country, String description, String category) {
        Destination d = new Destination();
        d.setCity(city);
        d.setCountry(country);
        d.setDescription(description);
        d.setCategory(category);
        d.setTrip(null); // important : pas liée à un voyage
        destinationDAO.save(d);
        return d;
    }



    // --- Méthodes communes ---
    public Destination getDestinationById(Long id) {
        return destinationDAO.findById(id);
    }

    public List<Destination> getAll() {
        return destinationDAO.findAll(); // doit exister dans le DAO
    }

    public void updateDestination(Destination destination) {
        destinationDAO.update(destination);
    }

    public void deleteDestination(Long id) {
        Destination d = destinationDAO.findById(id);
        if (d != null) destinationDAO.delete(d);
    }
}
