package com.tripplanner.controller;

import com.tripplanner.models.*;
import com.tripplanner.services.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private final TripService tripService = new TripService();
    private final PlanningService planningService = new PlanningService();
    private final AccommodationService accommodationService = new AccommodationService();
    private final ActivityService activityService = new ActivityService();
    private final TransportationService transportationService = new TransportationService();
    private final MatchService matchService = new MatchService();
    private final EventService eventService = new EventService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("utilisateur");

        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        // Récupérer les voyages de l'utilisateur
        List<Trip> trips = tripService.getTripsByUser(user);
        request.setAttribute("trips", trips);

        // Maps pour chaque type d'élément par voyage
        Map<Long, List<Accommodation>> accommodationsMap = new HashMap<>();
        Map<Long, List<Activity>> activitiesMap = new HashMap<>();
        Map<Long, List<Transportation>> transportationsMap = new HashMap<>();
        Map<Long, List<Match>> matchesMap = new HashMap<>();
        Map<Long, List<Event>> eventsMap = new HashMap<>();
        Map<Long, Map<String, List<String>>> planningMap = new HashMap<>();

        for (Trip trip : trips) {
            Long tripId = trip.getId();

            accommodationsMap.put(tripId, accommodationService.getByTrip(tripId));
            activitiesMap.put(tripId, activityService.getActivitiesByTrip(tripId));
            transportationsMap.put(tripId, transportationService.getTransportationsByTrip(tripId));
            matchesMap.put(tripId, matchService.getMatchesByTrip(tripId));
            eventsMap.put(tripId, eventService.getEventsByTrip(tripId));
            planningMap.put(tripId, planningService.generateOptimizedPlanning(tripId, null));
        }

        request.setAttribute("accommodationsMap", accommodationsMap);
        request.setAttribute("activitiesMap", activitiesMap);
        request.setAttribute("transportationsMap", transportationsMap);
        request.setAttribute("matchesMap", matchesMap);
        request.setAttribute("eventsMap", eventsMap);
        request.setAttribute("planningMap", planningMap);

        request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp")
                .forward(request, response);
    }
}
