package com.tripplanner.controller.admin;

import com.tripplanner.models.Event;
import com.tripplanner.services.EventService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.time.LocalDateTime;

@WebServlet("/adminEvent")
public class AdminEventServlet extends HttpServlet {

    private final EventService eventService = new EventService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("edit".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            Event event = eventService.getEventById(id);
            req.setAttribute("event", event);
        }
        req.getRequestDispatcher("/WEB-INF/views/admin/eventForm.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String type = req.getParameter("type");
        String venue = req.getParameter("venue");
        String description = req.getParameter("description");
        double price = Double.parseDouble(req.getParameter("price"));
        LocalDateTime start = LocalDateTime.parse(req.getParameter("start"));
        LocalDateTime end = LocalDateTime.parse(req.getParameter("end"));

        String action = req.getParameter("action");
        if ("edit".equals(action)) {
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
        } else {
            eventService.createAdminEvent(name, type, start, end, venue, price, description);
        }

        resp.sendRedirect("adminEvent");
    }
}
