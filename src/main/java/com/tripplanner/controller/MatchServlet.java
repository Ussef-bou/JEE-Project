package com.tripplanner.controller;


import com.tripplanner.services.MatchService;

import com.tripplanner.services.TripService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


@WebServlet("/match")
public class MatchServlet extends HttpServlet {

    private final MatchService matchService = new MatchService();


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action");
        Long tripId = Long.parseLong(request.getParameter("tripId"));

        if ("list".equals(action)) {
            request.setAttribute("matches", matchService.getMatchesByTrip(tripId));
            request.setAttribute("tripId", tripId);
            request.getRequestDispatcher("/WEB-INF/views/matches/list.jsp").forward(request, response);

        } else {
            response.sendRedirect("dashboard");
        }
    }


}