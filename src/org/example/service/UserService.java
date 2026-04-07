package org.example.service;

import org.example.dao.UserDAO;
import org.example.model.User;

import java.util.List;

public class UserService {

    private final UserDAO dao = new UserDAO();

    public boolean inscrire(User u)       { return dao.save(u); }
    public boolean modifier(User u)       { return dao.update(u); }
    public boolean supprimer(int id)      { return dao.delete(id); }
    public List<User> tousLesUsers()      { return dao.findAll(); }
    public User findById(int id)          { return dao.findById(id); }

    /**
     * Connexion simplifiée : cherche par nom+prénom, crée le compte si inexistant.
     */
    public User connecterOuCreer(String nom, String prenom, int age) {
        User existing = dao.findByNomPrenom(nom, prenom);
        if (existing != null) return existing;

        User newUser = new User(nom, prenom, age);
        dao.save(newUser);
        return newUser;
    }
}