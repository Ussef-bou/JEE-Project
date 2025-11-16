package com.tripplanner.controller.admin;

import com.tripplanner.models.Transportation;
import com.tripplanner.services.DestinationService;
import com.tripplanner.services.TransportationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/adminTransportations")
public class AdminTransportationsServlet extends HttpServlet {

    private final TransportationService transportationService = new TransportationService();
    private final DestinationService destinationService = new DestinationService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "create":
                request.setAttribute("destinations", destinationService.getAll());
                request.getRequestDispatcher("/WEB-INF/views/admin/transportationForm.jsp").forward(request, response);
                break;

            case "edit":
                try {
                    Long id = Long.parseLong(request.getParameter("id"));
                    Transportation t = transportationService.getTransportationById(id);
                    request.setAttribute("transportation", t);
                    request.setAttribute("destinations", destinationService.getAll());
                    request.getRequestDispatcher("/WEB-INF/views/admin/transportationForm.jsp").forward(request, response);
                } catch (Exception e) {
                    response.sendRedirect("adminTransportations?action=list");
                }
                break;

            case "delete":
                try {
                    Long id = Long.parseLong(request.getParameter("id"));
                    transportationService.deleteTransportation(id);
                } catch (Exception ignored) {}
                response.sendRedirect("adminTransportations?action=list");
                break;

            case "list":
            default:
                List<Transportation> transportations = transportationService.getAllTransportations();
                request.setAttribute("transportations", transportations);
                request.getRequestDispatcher("/WEB-INF/views/admin/transportationList.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String type = request.getParameter("type");
        String company = request.getParameter("company");
        String departure = request.getParameter("departure");
        String arrival = request.getParameter("arrival");
        double price = Double.parseDouble(request.getParameter("price"));
        String city = request.getParameter("city");

        if ("create".equals(action)) {
            transportationService.createTransportationAdmin(type, company, price, departure, arrival, city);
        } else if ("update".equals(action)) {
            try {
                Long id = Long.parseLong(request.getParameter("id"));
                Transportation t = transportationService.getTransportationById(id);
                if (t != null) {
                    t.setType(type);
                    t.setCompany(company);
                    t.setPrice(price);
                    t.setDeparture(departure);
                    t.setArrival(arrival);
                    t.setCity(city);
                    transportationService.updateTransportation(t);
                }
            } catch (Exception ignored) {}
        }

        response.sendRedirect("adminTransportations?action=list");
    }
}
