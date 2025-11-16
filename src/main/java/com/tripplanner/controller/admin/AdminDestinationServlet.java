package com.tripplanner.controller.admin;

import com.tripplanner.models.Destination;
import com.tripplanner.services.DestinationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/adminDestinations")
public class AdminDestinationServlet extends HttpServlet {

    private final DestinationService destinationService = new DestinationService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "create":
                request.getRequestDispatcher("/WEB-INF/views/admin/destinationsForm.jsp").forward(request, response);
                break;

            case "edit":
                try {
                    Long id = Long.parseLong(request.getParameter("id"));
                    Destination d = destinationService.getDestinationById(id);
                    request.setAttribute("destination", d);
                    request.getRequestDispatcher("/WEB-INF/views/admin/destinationsForm.jsp").forward(request, response);
                } catch (Exception e) {
                    response.sendRedirect("adminDestinations?action=list");
                }
                break;

            case "delete":
                try {
                    Long id = Long.parseLong(request.getParameter("id"));
                    destinationService.deleteDestination(id);
                } catch (Exception ignored) {}
                response.sendRedirect("adminDestinations?action=list");
                break;

            case "list":
            default:
                List<Destination> destinations = destinationService.getAll();
                request.setAttribute("destinations", destinations);
                request.getRequestDispatcher("/WEB-INF/views/admin/destinationsList.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String city = request.getParameter("city");
        String country = request.getParameter("country");
        String description = request.getParameter("description");
        String category = request.getParameter("category");

        if ("create".equals(action)) {
            destinationService.createGlobalDestination(city, country, description, category);
        } else if ("update".equals(action)) {
            try {
                Long id = Long.parseLong(request.getParameter("id"));
                Destination d = destinationService.getDestinationById(id);
                if (d != null) {
                    d.setCity(city);
                    d.setCountry(country);
                    d.setDescription(description);
                    d.setCategory(category);
                    destinationService.updateDestination(d);
                }
            } catch (Exception ignored) {}
        }

        response.sendRedirect("adminDestinations?action=list");
    }
}
