package com.tripplanner.controller;

import com.tripplanner.models.Accommodation;
import com.tripplanner.models.Trip;
import com.tripplanner.services.AccommodationService;
import com.tripplanner.services.TripService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/accommodations")
public class AccommodationServlet extends HttpServlet {

    private final AccommodationService accommodationService = new AccommodationService();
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
                deleteAccommodation(request, response);
                break;
            case "details":
                viewDetails(request, response);
                break;
            case "list":
            default:
                listAccommodations(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("create".equals(action)) {
            createAccommodation(request, response);
        } else if ("update".equals(action)) {
            updateAccommodation(request, response);
        }
    }

    // --- Méthodes privées ---

    private void listAccommodations(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Trip trip = (Trip) session.getAttribute("currentTrip");
        if (trip == null) {
            response.sendRedirect("accommodations?action=list");
            return;
        }
        List<Accommodation> accommodations = accommodationService.getByTrip(trip.getId());
        request.setAttribute("accommodations", accommodations);
        request.getRequestDispatcher("/WEB-INF/views/accommodations/list.jsp").forward(request, response);
    }

    private void showCreateForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/accommodations/manage.jsp").forward(request, response);
    }

    private void createAccommodation(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        Trip trip = (Trip) session.getAttribute("currentTrip");

        String name = request.getParameter("name");
        String type = request.getParameter("type");
        double price = Double.parseDouble(request.getParameter("price"));
        String address = request.getParameter("address");

        accommodationService.createAccommodation(name, type, price, address, trip);
        response.sendRedirect("accommodations?action=list");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Accommodation accommodation = accommodationService.getAccommodationById(id);
        request.setAttribute("accommodation", accommodation);
        request.getRequestDispatcher("/WEB-INF/views/accommodations/manage.jsp").forward(request, response);
    }

    private void updateAccommodation(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Accommodation accommodation = accommodationService.getAccommodationById(id);
        if (accommodation != null) {
            accommodation.setName(request.getParameter("name"));
            accommodation.setType(request.getParameter("type"));
            accommodation.setPrice(Double.parseDouble(request.getParameter("price")));
            accommodation.setAddress(request.getParameter("address"));
            accommodationService.updateAccommodation(accommodation);
        }
        response.sendRedirect("accommodations?action=list");
    }

    private void deleteAccommodation(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        accommodationService.deleteAccommodation(id);
        response.sendRedirect("accommodations?action=list");
    }

    private void viewDetails(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Accommodation accommodation = accommodationService.getAccommodationById(id);
        request.setAttribute("accommodation", accommodation);
        request.getRequestDispatcher("/WEB-INF/views/accommodations/manage.jsp").forward(request, response);
    }
}
