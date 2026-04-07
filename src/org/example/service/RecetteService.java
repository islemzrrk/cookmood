package org.example.service;

import org.example.dao.RecetteDAO;
import org.example.model.*;

import java.util.*;

public class RecetteService {

    private final RecetteDAO dao;

    public RecetteService() {
        this.dao = new RecetteDAO();
    }

    // ─── CRUD (délègue au DAO) ────────────────────────────────────────────────

    public boolean ajouterRecette(Recette r)     { return dao.save(r); }
    public boolean modifierRecette(Recette r)    { return dao.update(r); }
    public boolean supprimerRecette(int id)      { return dao.delete(id); }
    public List<Recette> toutesLesRecettes()     { return dao.findAll(); }
    public List<Recette> rechercher(String q)    { return dao.search(q); }

    // ─── Scoring d'ingrédients ────────────────────────────────────────────────

    public int calculerScore(Recette r, List<String> userIngredients) {
        int match = 0;
        for (String ing : r.getIngredients()) {
            if (userIngredients.stream()
                    .anyMatch(u -> u.equalsIgnoreCase(ing.trim()))) {
                match++;
            }
        }
        return match;
    }

    // ─── Recommandation principale ────────────────────────────────────────────

    public List<Recette> recommander(Mood mood, Weather weather,
                                     List<String> userIngredients, int age) {

        List<Recette> candidates = dao.findByMoodAndWeather(mood, weather);
        List<Recette> result = new ArrayList<>();

        boolean noIngredients = userIngredients == null || userIngredients.isEmpty()
                || (userIngredients.size() == 1 && userIngredients.get(0).isBlank());

        for (Recette r : candidates) {
            if (r.isAlcool() && age < 18) continue;

            if (noIngredients) {
                result.add(r);
            } else {
                if (calculerScore(r, userIngredients) > 0) {
                    result.add(r);
                }
            }
        }

        if (!noIngredients) {
            result.sort((a, b) ->
                    calculerScore(b, userIngredients) - calculerScore(a, userIngredients));
        }

        return result;
    }
}