package com.tripplanner.controller;

import com.tripplanner.models.Trip;
import com.tripplanner.models.User;
import com.tripplanner.services.PlanningService;
import com.tripplanner.services.TripService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/planning")
public class PlanningServlet extends HttpServlet {

    private final TripService tripService = new TripService();
    private final PlanningService planningService = new PlanningService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("utilisateur");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String tripIdParam = request.getParameter("tripId");
        if (tripIdParam == null) {
            response.sendRedirect("trips");
            return;
        }

        Long tripId = Long.parseLong(tripIdParam);
        Trip trip = tripService.getTripById(tripId);
        if (trip == null) {
            response.sendRedirect("trips");
            return;
        }

        Map<String, List<String>> planning = planningService.generateOptimizedPlanning(tripId, null);

        request.setAttribute("trip", trip);
        request.setAttribute("planning", planning);
        request.getRequestDispatcher("/WEB-INF/views/trips/planning.jsp").forward(request, response);
    }
}
