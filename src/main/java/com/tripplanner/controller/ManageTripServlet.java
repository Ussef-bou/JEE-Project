package com.tripplanner.controller;

import com.tripplanner.models.*;
import com.tripplanner.services.TripService;
import com.tripplanner.services.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/manageTrip")
public class ManageTripServlet extends HttpServlet {

    private final TripService tripService = new TripService();
    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action) || "edit".equals(action)) {
            request.setAttribute("events", tripService.getAllEvents());
            request.setAttribute("destinations", tripService.getAllDestinations());

            if ("edit".equals(action)) {
                Long id = Long.parseLong(request.getParameter("id"));
                Trip trip = tripService.getTripById(id);
                request.setAttribute("trip", trip);
            }

            request.getRequestDispatcher("/WEB-INF/views/admin/tripForm.jsp").forward(request, response);
            return;
        }

        if ("delete".equals(action)) {
            Long id = Long.parseLong(request.getParameter("id"));
            tripService.deleteTrip(id);
            response.sendRedirect("manageTrip");
            return;
        }

        // Liste de tous les voyages
        List<Trip> trips = tripService.getAllTrips();
        request.setAttribute("trips", trips);
        request.getRequestDispatcher("/WEB-INF/views/admin/tripList.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        String title = request.getParameter("title");
        LocalDate startDate = LocalDate.parse(request.getParameter("startDate"), formatter);
        LocalDate endDate = LocalDate.parse(request.getParameter("endDate"), formatter);
        Long userId = Long.parseLong(request.getParameter("userId"));
        User user = userService.getUserById(userId);

        // Récupérer les IDs d’événements sélectionnés
        String[] eventIdsParam = request.getParameterValues("eventIds");
        List<Long> eventIds = new ArrayList<>();
        if (eventIdsParam != null) {
            for (String s : eventIdsParam) eventIds.add(Long.parseLong(s));
        }

        // Récupérer les IDs de destinations sélectionnées
        String[] destinationIdsParam = request.getParameterValues("destinationIds");
        List<Long> destinationIds = new ArrayList<>();
        if (destinationIdsParam != null) {
            for (String s : destinationIdsParam) destinationIds.add(Long.parseLong(s));
        }

        if ("add".equals(action)) {
            tripService.createTrip(title, startDate, endDate, user, eventIds, destinationIds);
        } else if ("edit".equals(action)) {
            Long tripId = Long.parseLong(request.getParameter("id"));
            Trip trip = tripService.getTripById(tripId);
            trip.setTitle(title);
            trip.setStartDate(startDate);
            trip.setEndDate(endDate);
            trip.setUser(user);
            trip.setEvents(tripService.getAllEvents()); // ou garder les events sélectionnés selon la logique
            trip.setDestinations(tripService.getAllDestinations()); // ou garder les destinations sélectionnées
            trip.setEstimatedBudget(trip.calculateTotalBudget());
            tripService.updateTrip(trip);
        }

        response.sendRedirect("manageTrip");
    }
}
