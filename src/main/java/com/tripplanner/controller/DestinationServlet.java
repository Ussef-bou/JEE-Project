package com.tripplanner.controller;

import com.tripplanner.models.Destination;
import com.tripplanner.models.Trip;
import com.tripplanner.services.DestinationService;
import com.tripplanner.services.TripService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/destinations")
public class DestinationServlet extends HttpServlet {

    private final DestinationService destinationService = new DestinationService();
    private final TripService tripService = new TripService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "create":
                showCreateForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteDestination(request, response);
                break;
            case "details":
                viewDetails(request, response);
                break;
            case "list":
            default:
                listDestinations(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("create".equals(action)) {
            createDestination(request, response);
        } else if ("update".equals(action)) {
            updateDestination(request, response);
        }
    }

    // --- Méthodes privées ---

    private void listDestinations(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Trip trip = (Trip) session.getAttribute("currentTrip");
        if (trip == null) {
            response.sendRedirect("destinations?action=list");
            return;
        }
        List<Destination> destinations = destinationService.getDestinationsByTrip(trip.getId());
        request.setAttribute("destinations", destinations);
        request.getRequestDispatcher("/WEB-INF/views/destinations/list.jsp").forward(request, response);
    }

    private void showCreateForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/destinations/manage.jsp").forward(request, response);
    }

    private void createDestination(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        Trip trip = (Trip) session.getAttribute("currentTrip");

        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String country = request.getParameter("country");
        String category = request.getParameter("category");

        destinationService.addDestination(name, description, category,country, trip);
        response.sendRedirect("destinations?action=list");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Destination destination = destinationService.getDestinationById(id);
        request.setAttribute("destination", destination);
        request.getRequestDispatcher("/WEB-INF/views/destinations/manage.jsp").forward(request, response);
    }

    private void updateDestination(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Destination destination = destinationService.getDestinationById(id);
        if (destination != null) {
            destination.setCity(request.getParameter("city"));
            destination.setDescription(request.getParameter("description"));
            destination.setCountry(request.getParameter("country"));
            destinationService.updateDestination(destination);
        }
        response.sendRedirect("destinations?action=list");
    }

    private void deleteDestination(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        destinationService.deleteDestination(id);
        response.sendRedirect("destinations?action=list");
    }

    private void viewDetails(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Destination destination = destinationService.getDestinationById(id);
        request.setAttribute("destination", destination);
        request.getRequestDispatcher("/WEB-INF/views/destinations/manage.jsp").forward(request, response);
    }
}
