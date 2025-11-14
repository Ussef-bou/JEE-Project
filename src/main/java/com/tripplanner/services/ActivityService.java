package com.tripplanner.services;

import com.tripplanner.dao.ActivityDAO;
import com.tripplanner.models.Activity;
import com.tripplanner.models.Destination;
import com.tripplanner.models.Event;
import com.tripplanner.models.Trip;

import java.time.LocalDateTime;
import java.util.List;

public class ActivityService {

    private final ActivityDAO activityDAO = new ActivityDAO();

    // --- Méthode Admin (création sans Trip ni Event) ---
    public Activity createActivityAdmin(String name, String category, double price, String description, String city,Destination destination) {
        Activity activity = new Activity();
        activity.setName(name);
        activity.setCategory(category);
        activity.setPrice(price);
        activity.setDescription(description);
        activity.setCity(city);
        activity.setDestination(null);
        activity.setTrip(null);  // admin
        activity.setEvent(null); // admin
        activityDAO.save(activity);
        return activity;
    }

    // --- Méthodes existantes inchangées ---
    public Activity createActivity(String name, String category, double price, String description,
                                   LocalDateTime startTime, LocalDateTime endTime,
                                   Destination destination, Event event, Trip trip) {
        Activity activity = new Activity(name, category, price, description, startTime, endTime, trip);
        activity.setDestination(destination);
        activity.setEvent(event);
        activityDAO.save(activity);
        return activity;
    }

    public void updateActivity(Activity activity) {
        activityDAO.update(activity);
    }

    public void deleteActivity(Long id) {
        Activity activity = activityDAO.findById(id);
        if (activity != null) {
            activityDAO.delete(activity);
        }
    }

    public Activity getActivityById(Long id) {
        return activityDAO.findById(id);
    }

    public List<Activity> getAllActivities() {
        return activityDAO.findAll();
    }

    public List<Activity> getActivitiesByTrip(Long tripId) {
        return activityDAO.findByTripId(tripId);
    }

    public List<Activity> getActivitiesByCategory(String category) {
        return activityDAO.findByCategory(category);
    }
}
