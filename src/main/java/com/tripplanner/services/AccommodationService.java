package com.tripplanner.services;

import com.tripplanner.dao.AccommodationDAO;
import com.tripplanner.models.Accommodation;
import com.tripplanner.models.Destination;
import com.tripplanner.models.Trip;
import java.util.List;

public class AccommodationService {

    private final AccommodationDAO dao = new AccommodationDAO();

    // Création standard liée à un Trip
    public Accommodation createAccommodation(String name, String type, double price, String address, Trip trip) {
        Accommodation acc = new Accommodation(name, type, price, address);
        acc.setTrip(trip);
        dao.save(acc);
        return acc;
    }

    // --- Méthode Admin (création sans Trip) ---
    public Accommodation createAccommodationAdmin(String name, String type, double price, String address, Destination destination) {
        Accommodation acc = new Accommodation(name, type, price, address);
        acc.setDestination(destination);
        acc.setTrip(null); // admin
        dao.save(acc);
        return acc;
    }

    public Accommodation getAccommodationById(Long id) {
        return dao.findById(id);
    }

    public List<Accommodation> getAll() {
        return dao.findAll();
    }

    public List<Accommodation> getByTrip(Long tripId) {
        return dao.findByTrip(tripId);
    }

    public void updateAccommodation(Accommodation acc) {
        dao.update(acc);
    }

    public void deleteAccommodation(Long id) {
        Accommodation acc = dao.findById(id);
        if (acc != null) dao.delete(acc);
    }
}
