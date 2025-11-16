package com.tripplanner.services;

import com.tripplanner.dao.MatchDAO;
import com.tripplanner.models.Match;

import java.util.List;

public class MatchService {

    private final MatchDAO matchDAO = new MatchDAO();


    public void createOrUpdateMatch(Match match) {
        matchDAO.save(match);
    }


    public Match getMatchById(Long id) {
        return matchDAO.getById(id);
    }


    public List<Match> getAllMatches() {
        return matchDAO.findAll();
    }


    public List<Match> getMatchesByTrip(Long tripId) {
        return matchDAO.getMatchesByTrip(tripId);
    }


    public void deleteMatch(Long id) {
        Match match = getMatchById(id);
        if (match != null) {
            matchDAO.delete(match);
        }
    }
}
