package com.tripplanner.services;

import com.tripplanner.dao.StadeDAO;
import com.tripplanner.models.Event;
import com.tripplanner.models.Stade;

import java.util.List;

public class StadeService {

    private final StadeDAO dao = new StadeDAO();

    public Stade createStade(String nom, String ville, int capacite, Event event) {
        Stade s = new Stade(nom, ville, capacite, event);
        dao.save(s);
        return s;
    }

    public List<Stade> getAllStades() { return dao.findAll(); }

    public Stade getById(Long id) { return dao.findById(id); }

    public void update(Stade s) { dao.update(s); }

    public void delete(Long id) {
        Stade s = dao.findById(id);
        if (s != null) dao.delete(s);
    }
}
