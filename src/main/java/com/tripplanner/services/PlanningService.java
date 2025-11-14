package com.tripplanner.services;

import com.tripplanner.dao.TripDAO;
import com.tripplanner.models.*;

import java.util.*;

public class PlanningService {

    private final TripDAO tripDAO = new TripDAO();

    /**
     * Génère le planning optimisé pour un voyage.
     *
     * @param tripId     l'ID du voyage
     * @param typeFilter type d'activité à filtrer (null = toutes)
     * @return Map<"Jour X", Liste des éléments du planning>
     */
    public Map<String, List<String>> generateOptimizedPlanning(Long tripId, String typeFilter) {
        Trip trip = tripDAO.findById(tripId);
        Map<String, List<String>> planning = new LinkedHashMap<>();
        if (trip == null) return planning;

        int totalDays = trip.getTotalDays();
        List<Accommodation> accommodations = trip.getAccommodations();
        List<Activity> activities = trip.getActivities();
        List<Transportation> transportations = trip.getTransportations();
        List<Match> matches = trip.getMatches();
        List<Event> events = trip.getEvents();

        // Indexer les activités par ville
        Map<String, List<Activity>> activitiesByCity = new HashMap<>();
        for (Activity a : activities) {
            activitiesByCity.computeIfAbsent(a.getDestination().getCity(), k -> new ArrayList<>()).add(a);
        }

        for (int dayIndex = 0; dayIndex < totalDays; dayIndex++) {
            String dayLabel = "Jour " + (dayIndex + 1);
            List<String> dayPlan = new ArrayList<>();

            // 1️⃣ Hébergement
            if (!accommodations.isEmpty()) {
                Accommodation acc = accommodations.get(dayIndex % accommodations.size());
                dayPlan.add("🏨 Hébergement : " + acc.getName() + " à " + acc.getDestination().getCity());
            }

            // 2️⃣ Matchs
            Match matchToday = null;
            if (!matches.isEmpty()) {
                matchToday = matches.get(dayIndex % matches.size());
                dayPlan.add("⚽ Match : " + matchToday.getTeamA() + " vs " + matchToday.getTeamB() +
                        " au " + matchToday.getStade().getNom() + " - " + matchToday.getStade().getVille());
            }

            // 3️⃣ Activités
            if (matchToday != null) {
                String matchCity = matchToday.getStade().getVille();
                List<Activity> acts = activitiesByCity.getOrDefault(matchCity, Collections.emptyList());
                for (Activity a : acts) {
                    if (typeFilter == null || a.getCategory().equalsIgnoreCase(typeFilter)) {
                        dayPlan.add("🎯 Activité : " + a.getName() + " (" + a.getCategory() + ")");
                    }
                }
            } else {
                for (Activity a : activities) {
                    if (typeFilter == null || a.getCategory().equalsIgnoreCase(typeFilter)) {
                        dayPlan.add("🎯 Activité : " + a.getName() + " (" + a.getCategory() + ") à " + a.getDestination().getCity());
                    }
                }
            }

            // 4️⃣ Transport
            for (Transportation t : transportations) {
                dayPlan.add("🚗 Transport : " + t.getType() + " de " + t.getDeparture() + " à " + t.getArrival());
            }

            // 5️⃣ Événements
            for (Event e : events) {
                dayPlan.add("🏟️ Événement : " + e.getName() +
                        ((e.getDestination() != null) ? " - " + e.getDestination().getCity() : ""));
            }

            planning.put(dayLabel, dayPlan);
        }

        return planning;
    }
}
