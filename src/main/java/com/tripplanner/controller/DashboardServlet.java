package com.tripplanner.controller;

import com.tripplanner.models.*;
import com.tripplanner.services.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/dashboard")
public class DashboardServlet extends HttpServlet {

    private final UserService userService = new UserService();
    private final TripService tripService = new TripService();
    private final AccommodationService accommodationService = new AccommodationService();
    private final ActivityService activityService = new ActivityService();
    private final TransportationService transportationService = new TransportationService();
    private final EventService eventService = new EventService();
    private final DestinationService destinationService = new DestinationService();
    private final MatchService matchService = new MatchService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User admin = (User) session.getAttribute("utilisateur");

        if (admin == null) {
            response.sendRedirect("login");
            return;
        }

        // ---- Utilisateurs ----
        List<User> users = userService.getAllUsers();
        request.setAttribute("users", users);

        // ---- Voyages ----
        List<Trip> trips = tripService.getAllTrips();
        request.setAttribute("trips", trips);

        // ---- Destinations Admin (sans Trip) ----
        List<Destination> destinations = destinationService.getAll().stream()
                .filter(d -> d.getTrip() == null)
                .toList();
        request.setAttribute("destinations", destinations);

        // ---- Hébergements Admin (sans Trip) ----
        List<Accommodation> accommodations = accommodationService.getAll().stream()
                .filter(a -> a.getTrip() == null)
                .toList();
        request.setAttribute("accommodations", accommodations);

        // ---- Activités Admin (sans Trip) ----
        List<Activity> activities = activityService.getAllActivities().stream()
                .filter(a -> a.getTrip() == null)
                .toList();
        request.setAttribute("activities", activities);

        // ---- Transports Admin (sans Trip) ----
        List<Transportation> transportations = transportationService.getAllTransportations().stream()
                .filter(t -> t.getTrip() == null)
                .toList();
        request.setAttribute("transportations", transportations);

        // ---- Événements Admin (sans Trip) ----
        List<Event> events = eventService.getAllEvents().stream()
                .filter(e -> e.getTrip() == null)
                .toList();
        request.setAttribute("events", events);

        // ---- Matchs Admin (sans Trip) ----
        List<Match> matches = matchService.getAllMatches().stream()
                .filter(m -> m.getTrip() == null)
                .toList();
        request.setAttribute("matches", matches);

        // Forward vers JSP
        request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp")
                .forward(request, response);
    }
}
