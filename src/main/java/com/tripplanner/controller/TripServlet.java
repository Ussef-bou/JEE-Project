package com.tripplanner.controller;

import com.tripplanner.models.*;
import com.tripplanner.services.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/trips")
public class TripServlet extends HttpServlet {

    private final TripService tripService = new TripService();
    private final ActivityService activityService = new ActivityService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "create":
                request.setAttribute("destinations", tripService.getAllDestinations());
                request.setAttribute("activities", activityService.getAllActivities());
                request.getRequestDispatcher("/WEB-INF/views/trips/createTrip.jsp").forward(request, response);
                break;
            case "list":
            default:
                listTrips(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("create".equals(action)) createTrip(request, response);
    }

    private void listTrips(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("utilisateur");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        request.setAttribute("trips", tripService.getTripsByUser(user));
        request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
    }

    private void createTrip(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User user = (User) request.getSession().getAttribute("utilisateur");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String title = request.getParameter("title");
        LocalDate startDate = LocalDate.parse(request.getParameter("startDate"));
        LocalDate endDate = LocalDate.parse(request.getParameter("endDate"));
        String departureCity = request.getParameter("departureCity");

        // Destinations sélectionnées
        String[] destinationIdsParam = request.getParameterValues("destinationIds");
        List<Long> destinationIds = new ArrayList<>();
        if (destinationIdsParam != null) {
            for (String s : destinationIdsParam) destinationIds.add(Long.parseLong(s));
        }

        // Activités sélectionnées
        String[] activityIdsParam = request.getParameterValues("activityIds");
        List<Long> activityIds = new ArrayList<>();
        if (activityIdsParam != null) {
            for (String s : activityIdsParam) activityIds.add(Long.parseLong(s));
        }

        // Création du voyage
        Trip trip = tripService.createTrip(title, startDate, endDate, user, destinationIds, activityIds);


        // Redirection vers le planning
        response.sendRedirect("planning?tripId=" + trip.getId());
    }
}
