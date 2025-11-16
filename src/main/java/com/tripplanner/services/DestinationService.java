package com.tripplanner.services;

import com.tripplanner.dao.DestinationDAO;
import com.tripplanner.models.Destination;
import com.tripplanner.models.Trip;

import java.util.List;

public class DestinationService {

    private final DestinationDAO destinationDAO = new DestinationDAO();


    public Destination addDestination(String city, String country, String description, String category, Trip trip) {
        Destination d = new Destination(city, country, description, category, trip);
        destinationDAO.save(d);
        return d;
    }

    public List<Destination> getDestinationsByTrip(Long tripId) {
        return destinationDAO.findByTrip(tripId);
    }


    public Destination createGlobalDestination(String city, String country, String description, String category) {
        Destination d = new Destination();
        d.setCity(city);
        d.setCountry(country);
        d.setDescription(description);
        d.setCategory(category);
        d.setTrip(null);
        destinationDAO.save(d);
        return d;
    }




    public Destination getDestinationById(Long id) {
        return destinationDAO.findById(id);
    }

    public List<Destination> getAll() {
        return destinationDAO.findAll();
    }

    public void updateDestination(Destination destination) {
        destinationDAO.update(destination);
    }

    public void deleteDestination(Long id) {
        Destination d = destinationDAO.findById(id);
        if (d != null) destinationDAO.delete(d);
    }
}
