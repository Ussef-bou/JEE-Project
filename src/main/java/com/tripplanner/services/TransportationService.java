package com.tripplanner.services;

import com.tripplanner.dao.TransportationDAO;
import com.tripplanner.models.Destination;
import com.tripplanner.models.Transportation;
import com.tripplanner.models.Trip;

import java.time.LocalDateTime;
import java.util.List;

public class TransportationService {

    private final TransportationDAO dao = new TransportationDAO();

    public Transportation createTransportationAdmin(String type, String company, double price, String city) {
        Transportation t = new Transportation();
        t.setType(type);
        t.setCompany(company);
        t.setPrice(price);
        t.setCity(city);
        t.setTrip(null); // admin
        dao.save(t);
        return t;
    }


    // --- Méthodes existantes inchangées ---
    public Transportation createTransportation(String type, String company, double price,
                                               String departure, String arrival,
                                               LocalDateTime departureTime, LocalDateTime arrivalTime,
                                               Trip trip) {
        Transportation t = new Transportation(type, company, price, departure, arrival, departureTime, arrivalTime, trip);
        if (trip != null) t.setTrip(trip);
        dao.save(t);
        return t;
    }

    public Transportation getTransportationById(Long id) {
        return dao.findById(id);
    }

    public void updateTransportation(Transportation t) {
        dao.update(t);
    }

    public void deleteTransportation(Long id) {
        Transportation t = dao.findById(id);
        if (t != null) dao.delete(t);
    }

    public List<Transportation> getTransportationsByTrip(Long tripId) {
        return dao.findByTripId(tripId);
    }

    public List<Transportation> getAllTransportations() {
        return dao.findAll();
    }
}
