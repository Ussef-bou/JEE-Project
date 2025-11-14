package com.tripplanner.controller.admin;

import com.tripplanner.models.Event;
import com.tripplanner.models.Stade;
import com.tripplanner.services.EventService;
import com.tripplanner.services.StadeService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/adminStades")
public class AdminStadesServlet extends HttpServlet {

    private final StadeService stadeService = new StadeService();
    private final EventService eventService = new EventService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Event can25 = eventService.getEventById(1L); // CAN25
        List<Stade> stades = stadeService.getAllStades();

        req.setAttribute("stades", stades);
        req.setAttribute("event", can25);
        req.getRequestDispatcher("/WEB-INF/views/admin/stades.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        Long id = req.getParameter("id") != null && !req.getParameter("id").isEmpty() ? Long.parseLong(req.getParameter("id")) : null;
        String nom = req.getParameter("nom");
        String ville = req.getParameter("ville");
        int capacite = Integer.parseInt(req.getParameter("capacite"));

        Event can25 = eventService.getEventById(1L);

        if ("delete".equalsIgnoreCase(action) && id != null) {
            stadeService.delete(id);
        } else if (id != null) {
            Stade existing = stadeService.getById(id);
            existing.setNom(nom);
            existing.setVille(ville);
            existing.setCapacite(capacite);
            existing.setEvent(can25);
            stadeService.update(existing);
        } else {
            stadeService.createStade(nom, ville, capacite, can25);
        }

        resp.sendRedirect("adminStades");
    }
}
