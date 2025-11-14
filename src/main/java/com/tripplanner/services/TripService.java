package com.tripplanner.services;

import com.tripplanner.dao.*;
import com.tripplanner.models.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TripService {

    private final TripDAO tripDAO = new TripDAO();
    private final EventDAO eventDAO = new EventDAO();
    private final DestinationDAO destinationDAO = new DestinationDAO();
    private final ActivityDAO activityDAO = new ActivityDAO();
    private final MatchDAO matchDAO = new MatchDAO();

    // --- Créer un voyage pour un utilisateur ---
    public Trip createTrip(String title, LocalDate startDate, LocalDate endDate,
                           User user, List<Long> destinationIds, List<Long> activityIds) {

        Trip trip = new Trip(title, startDate, endDate, 0, user);

        // Destinations sélectionnées
        List<Destination> destinations = new ArrayList<>();
        if (destinationIds != null) {
            for (Long id : destinationIds) {
                Destination d = destinationDAO.findById(id);
                if (d != null) destinations.add(d);
            }
        }
        trip.setDestinations(destinations);

        // Activités sélectionnées
        List<Activity> activities = new ArrayList<>();
        if (activityIds != null) {
            for (Long id : activityIds) {
                Activity a = activityDAO.findById(id);
                if (a != null) activities.add(a);
            }
        }
        trip.setActivities(activities);

        // Matchs et événements sont ajoutés plus tard, ici vide
        trip.setMatches(new ArrayList<>());
        trip.setEvents(eventDAO.findAll());

        // Calcul du budget estimé
        trip.setEstimatedBudget(trip.calculateTotalBudget());

        // Sauvegarde
        tripDAO.save(trip);

        return trip;
    }

    public List<Trip> getTripsByUser(User user) {
        return tripDAO.findByUser(user);
    }

    public Trip getTripById(Long id) {
        return tripDAO.findById(id);
    }

    public void deleteTrip(Long id) {
        Trip trip = tripDAO.findById(id);
        if (trip != null) tripDAO.delete(trip);
    }

    public void updateTrip(Trip trip) {
        tripDAO.update(trip);
    }

    public List<Trip> getAllTrips() {
        return tripDAO.findAll();
    }

    public List<Event> getAllEvents() {
        return eventDAO.findAll();
    }

    public List<Destination> getAllDestinations() {
        return destinationDAO.findAll();
    }
}
