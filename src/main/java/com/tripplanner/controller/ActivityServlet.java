package com.tripplanner.controller;

import com.tripplanner.models.Activity;
import com.tripplanner.models.Destination;
import com.tripplanner.models.Event;
import com.tripplanner.models.Trip;
import com.tripplanner.services.ActivityService;
import com.tripplanner.services.DestinationService;
import com.tripplanner.services.EventService;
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

@WebServlet("/activities")
public class ActivityServlet extends HttpServlet {

    private final ActivityService activityService = new ActivityService();
    private final TripService tripService = new TripService();
    private final DestinationService destinationService = new DestinationService();
    private final EventService eventService = new EventService();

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
                deleteActivity(request, response);
                break;
            case "details":
                viewDetails(request, response);
                break;
            case "list":
            default:
                listActivities(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("create".equals(action)) {
            createActivity(request, response);
        } else if ("update".equals(action)) {
            updateActivity(request, response);
        }
    }

    // --- Private Methods ---

    private void listActivities(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Trip trip = (Trip) session.getAttribute("currentTrip");
        if (trip == null) {
            response.sendRedirect("activities?action=list");
            return;
        }
        List<Activity> activities = activityService.getActivitiesByTrip(trip.getId());
        request.setAttribute("activities", activities);
        request.getRequestDispatcher("/WEB-INF/views/activities/list.jsp").forward(request, response);
    }

    private void showCreateForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/activities/manage.jsp").forward(request, response);
    }

    private void createActivity(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        Trip trip = (Trip) session.getAttribute("currentTrip");

        String name = request.getParameter("name");
        String description = request.getParameter("description");
        double price = Double.parseDouble(request.getParameter("price"));
        String category = request.getParameter("category");
        LocalDateTime startTime = LocalDateTime.parse(request.getParameter("startTime"));
        LocalDateTime endTime = LocalDateTime.parse(request.getParameter("endTime"));

        // Destination
        String destIdStr = request.getParameter("destinationId");
        Destination destination = null;
        if (destIdStr != null && !destIdStr.isEmpty()) {
            destination = destinationService.getDestinationById(Long.parseLong(destIdStr));
        }

        // Event
        String eventIdStr = request.getParameter("eventId");
        Event event = null;
        if (eventIdStr != null && !eventIdStr.isEmpty()) {
            event = eventService.getEventById(Long.parseLong(eventIdStr));
        }

        activityService.createActivity(name, category, price, description, startTime, endTime, destination, event, trip);

        response.sendRedirect("activities?action=list");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Activity activity = activityService.getActivityById(id);
        request.setAttribute("activity", activity);
        request.getRequestDispatcher("/WEB-INF/views/activities/manage.jsp").forward(request, response);
    }

    private void updateActivity(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Activity activity = activityService.getActivityById(id);
        if (activity != null) {
            activity.setName(request.getParameter("name"));
            activity.setDescription(request.getParameter("description"));
            activity.setPrice(Double.parseDouble(request.getParameter("price")));
            activity.setCategory(request.getParameter("category"));
            activity.setStartTime(LocalDateTime.parse(request.getParameter("startTime")));
            activity.setEndTime(LocalDateTime.parse(request.getParameter("endTime")));

            // Optionnel : update destination / event
            String destIdStr = request.getParameter("destinationId");
            if (destIdStr != null && !destIdStr.isEmpty()) {
                activity.setDestination(destinationService.getDestinationById(Long.parseLong(destIdStr)));
            }

            String eventIdStr = request.getParameter("eventId");
            if (eventIdStr != null && !eventIdStr.isEmpty()) {
                activity.setEvent(eventService.getEventById(Long.parseLong(eventIdStr)));
            }

            activityService.updateActivity(activity);
        }
        response.sendRedirect("activities?action=list");
    }

    private void deleteActivity(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        activityService.deleteActivity(id);
        response.sendRedirect("activities?action=list");
    }

    private void viewDetails(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Activity activity = activityService.getActivityById(id);
        request.setAttribute("activity", activity);
        request.getRequestDispatcher("/WEB-INF/views/activities/manage.jsp").forward(request, response);
    }
}
