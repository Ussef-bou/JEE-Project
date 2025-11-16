package com.tripplanner.controller.admin;

import com.tripplanner.models.Accommodation;
import com.tripplanner.models.Destination;
import com.tripplanner.services.AccommodationService;
import com.tripplanner.services.DestinationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/adminAccommodations")
public class AdminAccommodationsServlet extends HttpServlet {

    private final AccommodationService accommodationService = new AccommodationService();
    private final DestinationService destinationService = new DestinationService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "create":
                request.setAttribute("destinations", destinationService.getAll());
                request.getRequestDispatcher("/WEB-INF/views/admin/accommodationForm.jsp").forward(request, response);
                break;

            case "edit":
                try {
                    Long id = Long.parseLong(request.getParameter("id"));
                    Accommodation a = accommodationService.getAccommodationById(id);
                    request.setAttribute("accommodation", a);
                    request.setAttribute("destinations", destinationService.getAll());
                    request.getRequestDispatcher("/WEB-INF/views/admin/accommodationForm.jsp").forward(request, response);
                } catch (Exception e) {
                    response.sendRedirect("adminAccommodations?action=list");
                }
                break;

            case "delete":
                try {
                    Long id = Long.parseLong(request.getParameter("id"));
                    accommodationService.deleteAccommodation(id);
                } catch (Exception ignored) {}
                response.sendRedirect("adminAccommodations?action=list");
                break;

            case "list":
            default:
                List<Accommodation> accommodations = accommodationService.getAll();
                request.setAttribute("accommodations", accommodations);
                request.getRequestDispatcher("/WEB-INF/views/admin/accommodationList.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String name = request.getParameter("name");
        String type = request.getParameter("type");
        String priceStr = request.getParameter("price");
        String address = request.getParameter("address");
        String destinationIdStr = request.getParameter("destinationId");

        double price = 0.0;
        Long destinationId = null;
        try { price = Double.parseDouble(priceStr); } catch (Exception ignored) {}
        try { destinationId = Long.parseLong(destinationIdStr); } catch (Exception ignored) {}

        Destination destination = destinationId != null ? destinationService.getDestinationById(destinationId) : null;

        if ("create".equals(action)) {
            accommodationService.createAccommodationAdmin(name, type, price, address, destination);
        } else if ("update".equals(action)) {
            try {
                Long id = Long.parseLong(request.getParameter("id"));
                Accommodation a = accommodationService.getAccommodationById(id);
                if (a != null) {
                    a.setName(name);
                    a.setType(type);
                    a.setPrice(price);
                    a.setAddress(address);
                    a.setDestination(destination);
                    accommodationService.updateAccommodation(a);
                }
            } catch (Exception ignored) {}
        }

        response.sendRedirect("adminAccommodations?action=list");
    }
}
