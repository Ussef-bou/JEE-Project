package com.tripplanner.controller.admin;

import com.tripplanner.models.Event;
import com.tripplanner.services.EventService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

@WebServlet("/adminEvent")
public class AdminEventServlet extends HttpServlet {

    private final EventService eventService = new EventService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("edit".equals(action)) {
            try {
                Long id = Long.parseLong(req.getParameter("id"));
                Event event = eventService.getEventById(id);
                req.setAttribute("event", event);
            } catch (Exception ignored) {}
        }
        req.getRequestDispatcher("/WEB-INF/views/admin/eventForm.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String type = req.getParameter("type");
        String venue = req.getParameter("venue");
        String description = req.getParameter("description");
        String priceStr = req.getParameter("price");

        double price = 0.0;
        if (priceStr != null && !priceStr.isBlank()) {
            try { price = Double.parseDouble(priceStr); } catch (Exception ignored) {}
        }

        LocalDate startDate = LocalDate.parse(req.getParameter("start"));
        LocalDate endDate = LocalDate.parse(req.getParameter("end"));
        LocalDateTime start = startDate.atStartOfDay();
        LocalDateTime end = endDate.atStartOfDay();

        String action = req.getParameter("action");

        if ("update".equals(action)) {
            try {
                Long id = Long.parseLong(req.getParameter("id"));
                Event event = eventService.getEventById(id);
                if (event != null) {
                    event.setName(name);
                    event.setType(type);
                    event.setVenue(venue);
                    event.setDescription(description);
                    event.setPrice(price);
                    event.setStartTime(start);
                    event.setEndTime(end);
                    eventService.updateEvent(event);
                }
            } catch (Exception ignored) {}
        } else if ("create".equals(action)) {
            eventService.createAdminEvent(name, type, start, end, venue, price, description);
        }

        resp.sendRedirect("admin/dashboard");
    }
}
