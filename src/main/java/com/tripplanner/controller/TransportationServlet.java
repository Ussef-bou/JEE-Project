package com.tripplanner.controller;

import com.tripplanner.models.Transportation;
import com.tripplanner.models.Trip;
import com.tripplanner.services.TransportationService;
import com.tripplanner.services.TripService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet("/transportations")
public class TransportationServlet extends HttpServlet {

    private final TransportationService transportationService = new TransportationService();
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
                deleteTransportation(request, response);
                break;
            case "details":
                viewDetails(request, response);
                break;
            case "list":
            default:
                listTransportations(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("create".equals(action)) {
            createTransportation(request, response);
        } else if ("update".equals(action)) {
            updateTransportation(request, response);
        }
    }

    // --- Méthodes privées ---

    private void listTransportations(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Trip trip = (Trip) session.getAttribute("currentTrip");
        if (trip == null) {
            response.sendRedirect("transportations?action=list");
            return;
        }
        List<Transportation> transportations = transportationService.getTransportationsByTrip(trip.getId());
        request.setAttribute("transportations", transportations);
        request.getRequestDispatcher("/WEB-INF/views/transportations/list.jsp").forward(request, response);
    }

    private void showCreateForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/transportations/manage.jsp").forward(request, response);
    }

    private void createTransportation(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        Trip trip = (Trip) session.getAttribute("currentTrip");

        String type = request.getParameter("type");
        String company = request.getParameter("company");
        double price = Double.parseDouble(request.getParameter("price"));
        String departure = request.getParameter("departure");
        String arrival = request.getParameter("arrival");
        LocalDateTime departureTime = LocalDateTime.parse(request.getParameter("departureTime"));
        LocalDateTime arrivalTime = LocalDateTime.parse(request.getParameter("arrivalTime"));

        transportationService.createTransportation(type, company, price, departure, arrival, departureTime, arrivalTime, trip);
        response.sendRedirect("transportations?action=list");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Transportation transportation = transportationService.getTransportationById(id);
        request.setAttribute("transportation", transportation);
        request.getRequestDispatcher("/WEB-INF/views/transportations/manage.jsp").forward(request, response);
    }

    private void updateTransportation(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Transportation transportation = transportationService.getTransportationById(id);
        if (transportation != null) {
            transportation.setType(request.getParameter("type"));
            transportation.setCompany(request.getParameter("company"));
            transportation.setPrice(Double.parseDouble(request.getParameter("price")));
            transportation.setDeparture(request.getParameter("departure"));
            transportation.setArrival(request.getParameter("arrival"));
            transportationService.updateTransportation(transportation);
        }
        response.sendRedirect("transportations?action=list");
    }

    private void deleteTransportation(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        transportationService.deleteTransportation(id);
        response.sendRedirect("transportations?action=list");
    }

    private void viewDetails(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Transportation transportation = transportationService.getTransportationById(id);
        request.setAttribute("transportation", transportation);
        request.getRequestDispatcher("/WEB-INF/views/transportations/manage.jsp").forward(request, response);
    }
}
