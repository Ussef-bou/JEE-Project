package com.tripplanner.controller.admin;

import com.tripplanner.models.Activity;
import com.tripplanner.services.ActivityService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/adminActivities")
public class AdminActivitiesServlet extends HttpServlet {

    private final ActivityService activityService = new ActivityService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "create":
                request.getRequestDispatcher("/WEB-INF/views/admin/activityForm.jsp").forward(request, response);
                break;

            case "edit":
                try {
                    Long id = Long.parseLong(request.getParameter("id"));
                    Activity activity = activityService.getActivityById(id);
                    request.setAttribute("activity", activity);
                    request.getRequestDispatcher("/WEB-INF/views/admin/activityForm.jsp").forward(request, response);
                } catch (Exception e) {
                    response.sendRedirect("adminActivities?action=list");
                }
                break;

            case "delete":
                try {
                    Long id = Long.parseLong(request.getParameter("id"));
                    activityService.deleteActivity(id);
                } catch (Exception ignored) {}
                response.sendRedirect("adminActivities?action=list");
                break;

            case "list":
            default:
                List<Activity> activities = activityService.getAllActivities();
                request.setAttribute("activities", activities);
                request.getRequestDispatcher("/WEB-INF/views/admin/activityList.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String name = request.getParameter("name");
        String category = request.getParameter("category");
        String priceStr = request.getParameter("price");
        String description = request.getParameter("description");
        String city = request.getParameter("city");

        double price = 0.0;
        try { price = Double.parseDouble(priceStr); } catch (Exception ignored) {}

        if ("create".equals(action)) {
            activityService.createActivityAdmin(name, category, price, description, city, null);
        } else if ("update".equals(action)) {
            try {
                Long id = Long.parseLong(request.getParameter("id"));
                Activity activity = activityService.getActivityById(id);
                if (activity != null) {
                    activity.setName(name);
                    activity.setCategory(category);
                    activity.setPrice(price);
                    activity.setDescription(description);
                    activity.setCity(city);
                    activityService.updateActivity(activity);
                }
            } catch (Exception ignored) {}
        }

        response.sendRedirect("adminActivities?action=list");
    }
}
