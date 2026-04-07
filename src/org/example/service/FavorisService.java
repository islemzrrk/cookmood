package org.example.service;

import org.example.dao.FavorisDAO;
import org.example.model.Recette;

import java.util.List;

public class FavorisService {

    private final FavorisDAO dao = new FavorisDAO();

    public boolean ajouter(int userId, int recetteId)  { return dao.add(userId, recetteId); }
    public boolean retirer(int userId, int recetteId)  { return dao.remove(userId, recetteId); }
    public boolean estFavori(int userId, int recetteId){ return dao.isFavori(userId, recetteId); }
    public List<Recette> mesFavoris(int userId)        { return dao.findByUser(userId); }
}