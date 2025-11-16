package com.tripplanner.controller.admin;

import com.tripplanner.models.Match;
import com.tripplanner.models.Stade;
import com.tripplanner.services.MatchService;
import com.tripplanner.services.StadeService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@WebServlet("/adminmatches")
public class AdminMatchesServlet extends HttpServlet {

    private final MatchService matchService = new MatchService();
    private final StadeService stadeService = new StadeService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null || action.equals("list")) {
            List<Match> matches = matchService.getAllMatches();
            request.setAttribute("matches", matches);
            request.getRequestDispatcher("/WEB-INF/views/admin/matches.jsp").forward(request, response);
            return;
        }

        if ("create".equals(action)) {
            List<Stade> stades = stadeService.getAllStades();
            request.setAttribute("stades", stades);
            request.getRequestDispatcher("/WEB-INF/views/admin/matchForm.jsp").forward(request, response);
            return;
        }

        if ("edit".equals(action)) {
            try {
                Long id = Long.parseLong(request.getParameter("id"));
                Match match = matchService.getMatchById(id);
                List<Stade> stades = stadeService.getAllStades();
                request.setAttribute("match", match);
                request.setAttribute("stades", stades);
                request.getRequestDispatcher("/WEB-INF/views/admin/matchForm.jsp").forward(request, response);
            } catch (Exception e) {
                response.sendRedirect("adminmatches?action=list");
            }
            return;
        }

        if ("delete".equals(action)) {
            try {
                Long id = Long.parseLong(request.getParameter("id"));
                matchService.deleteMatch(id);
            } catch (Exception ignored) {}
            response.sendRedirect("adminmatches?action=list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String action = request.getParameter("action");

        try {
            Long stadeId = Long.parseLong(request.getParameter("stadeId"));
            Stade stade = stadeService.getById(stadeId);

            Match match;
            if ("update".equals(action)) {
                Long id = Long.parseLong(request.getParameter("id"));
                match = matchService.getMatchById(id);
            } else {
                match = new Match();
            }

            match.setTeamA(request.getParameter("teamA"));
            match.setTeamB(request.getParameter("teamB"));
            match.setStade(stade);
            match.setDate(LocalDate.parse(request.getParameter("date")));
            match.setTime(LocalTime.parse(request.getParameter("time")));
            match.setTournament("CAN 2025");

            matchService.createOrUpdateMatch(match);

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("adminmatches?action=list");
    }
}
