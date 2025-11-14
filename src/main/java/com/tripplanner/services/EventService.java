package com.tripplanner.services;

import com.tripplanner.dao.EventDAO;
import com.tripplanner.models.Event;
import com.tripplanner.models.Trip;
import com.tripplanner.models.Destination;

import java.time.LocalDateTime;
import java.util.List;

public class EventService {

    private final EventDAO eventDAO = new EventDAO();

    // --- Création pour l'utilisateur (lié à un trip et destination) ---
    public Event createUserEvent(String name, String type, LocalDateTime start, LocalDateTime end,
                                 String venue, double price, String description,
                                 Trip trip, Destination destination) {
        Event event = new Event();
        event.setName(name);
        event.setType(type);
        event.setStartTime(start);
        event.setEndTime(end);
        event.setVenue(venue);
        event.setPrice(price);
        event.setDescription(description);
        event.setTrip(trip);
        event.setDestination(destination);
        eventDAO.save(event);
        return event;
    }

    // --- Création pour l'admin (global, pas de trip) ---
    public Event createAdminEvent(String name, String type, LocalDateTime start, LocalDateTime end,
                                  String venue, double price, String description) {
        Event event = new Event();
        event.setName(name);
        event.setType(type);
        event.setStartTime(start);
        event.setEndTime(end);
        event.setVenue(venue);
        event.setPrice(price);
        event.setDescription(description);
        event.setTrip(null);
        event.setDestination(null);
        eventDAO.save(event);
        return event;
    }

    // --- Méthodes CRUD ---
    public List<Event> getAllEvents() { return eventDAO.findAll(); }

    public List<Event> getEventsByTrip(Long tripId) { return eventDAO.findByTrip(tripId); }

    public Event getEventById(Long id) { return eventDAO.findById(id); }

    public void updateEvent(Event event) { eventDAO.update(event); }

    public void deleteEvent(Long id) {
        Event e = eventDAO.findById(id);
        if (e != null) eventDAO.delete(e);
    }
}
