package com.tripplanner.controller;

import com.tripplanner.models.Trip;
import com.tripplanner.models.User;
import com.tripplanner.services.TripService;
import com.tripplanner.services.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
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

            request.getRequestDispatcher("/WEB-INF/views/trips/form.jsp").forward(request, response);
            return;
        }

        if ("delete".equals(action)) {
            Long id = Long.parseLong(request.getParameter("id"));
            tripService.deleteTrip(id);
            response.sendRedirect("manageTrip");
            return;
        }

        if ("details".equals(action)) {
            Long id = Long.parseLong(request.getParameter("id"));
            Trip trip = tripService.getTripById(id);
            request.setAttribute("trip", trip);
            request.getRequestDispatcher("/WEB-INF/views/trips/details.jsp").forward(request, response);
            return;
        }

        List<Trip> trips = tripService.getAllTrips();
        request.setAttribute("trips", trips);
        request.getRequestDispatcher("/WEB-INF/views/trips/list.jsp").forward(request, response);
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
        double estimatedBudget = Double.parseDouble(request.getParameter("estimatedBudget"));

        String[] destinationIdsParam = request.getParameterValues("destinationIds");
        List<Long> destinationIds = new ArrayList<>();
        if (destinationIdsParam != null) {
            for (String s : destinationIdsParam) destinationIds.add(Long.parseLong(s));
        }

        String[] eventIdsParam = request.getParameterValues("eventIds");
        List<Long> eventIds = new ArrayList<>();
        if (eventIdsParam != null) {
            for (String s : eventIdsParam) eventIds.add(Long.parseLong(s));
        }

        if ("add".equals(action)) {
            Trip trip = tripService.createTrip(title, startDate, endDate, user, destinationIds, eventIds);
            trip.setEstimatedBudget(estimatedBudget);
            tripService.updateTrip(trip);
        } else if ("edit".equals(action)) {
            Long tripId = Long.parseLong(request.getParameter("id"));
            Trip trip = tripService.getTripById(tripId);
            trip.setTitle(title);
            trip.setStartDate(startDate);
            trip.setEndDate(endDate);
            trip.setUser(user);
            trip.setDestinations(tripService.getAllDestinations());
            trip.setEvents(tripService.getAllEvents());
            trip.setEstimatedBudget(estimatedBudget);
            tripService.updateTrip(trip);
        }

        response.sendRedirect("manageTrip");
    }
}
