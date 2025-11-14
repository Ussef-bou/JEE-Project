package com.tripplanner.controller;

import com.tripplanner.models.Event;
import com.tripplanner.models.Trip;
import com.tripplanner.models.Destination;
import com.tripplanner.services.EventService;
import com.tripplanner.services.TripService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet("/events")
public class EventServlet extends HttpServlet {

    private final EventService eventService = new EventService();
    private final TripService tripService = new TripService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "create": showCreateForm(req, resp); break;
            case "edit": showEditForm(req, resp); break;
            case "delete": deleteEvent(req, resp); break;
            default: listEvents(req, resp); break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("create".equals(action)) createEvent(req, resp);
        else if ("update".equals(action)) updateEvent(req, resp);
    }

    private void listEvents(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Trip trip = (Trip) session.getAttribute("currentTrip");
        if (trip == null) {
            resp.sendRedirect("events?action=list");
            return;
        }
        List<Event> events = eventService.getEventsByTrip(trip.getId());
        req.setAttribute("events", events);
        req.getRequestDispatcher("/WEB-INF/views/events/list.jsp").forward(req, resp);
    }

    private void showCreateForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/events/form.jsp").forward(req, resp);
    }

    private void createEvent(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession();
        Trip trip = (Trip) session.getAttribute("currentTrip");
        if (trip == null) { resp.sendRedirect("events"); return; }

        String title = req.getParameter("title");
        String type = req.getParameter("type");
        String venue = req.getParameter("venue");
        String description = req.getParameter("description");
        double price = Double.parseDouble(req.getParameter("price"));
        LocalDateTime start = LocalDateTime.parse(req.getParameter("start"));
        LocalDateTime end = LocalDateTime.parse(req.getParameter("end"));
        Destination dest = trip.getDestinations().isEmpty() ? null : trip.getDestinations().get(0);

        eventService.createUserEvent(title, type, start, end, venue, price, description, trip, dest);
        resp.sendRedirect("events?action=list");
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Long.parseLong(req.getParameter("id"));
        Event event = eventService.getEventById(id);
        req.setAttribute("event", event);
        req.getRequestDispatcher("/WEB-INF/views/events/form.jsp").forward(req, resp);
    }

    private void updateEvent(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = Long.parseLong(req.getParameter("id"));
        Event event = eventService.getEventById(id);
        if (event != null) {
            event.setName(req.getParameter("title"));
            event.setType(req.getParameter("type"));
            event.setVenue(req.getParameter("venue"));
            event.setStartTime(LocalDateTime.parse(req.getParameter("start")));
            event.setEndTime(LocalDateTime.parse(req.getParameter("end")));
            event.setPrice(Double.parseDouble(req.getParameter("price")));
            event.setDescription(req.getParameter("description"));
            eventService.updateEvent(event);
        }
        resp.sendRedirect("events?action=list");
    }

    private void deleteEvent(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = Long.parseLong(req.getParameter("id"));
        eventService.deleteEvent(id);
        resp.sendRedirect("events?action=list");
    }
}
