package com.tripplanner.services;

import com.tripplanner.dao.MatchDAO;
import com.tripplanner.models.Match;

import java.util.List;

public class MatchService {

    private final MatchDAO matchDAO = new MatchDAO();

    // Création ou mise à jour
    public void createOrUpdateMatch(Match match) {
        matchDAO.save(match);
    }

    // Récupérer un match par son ID
    public Match getMatchById(Long id) {
        return matchDAO.getById(id);
    }

    // Récupérer tous les matchs
    public List<Match> getAllMatches() {
        return matchDAO.findAll();
    }

    // Récupérer les matchs d'un voyage spécifique
    public List<Match> getMatchesByTrip(Long tripId) {
        return matchDAO.getMatchesByTrip(tripId);
    }

    // Supprimer un match
    public void deleteMatch(Long id) {
        Match match = getMatchById(id);
        if (match != null) {
            matchDAO.delete(match);
        }
    }
}
