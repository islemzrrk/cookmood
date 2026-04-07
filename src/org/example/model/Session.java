package org.example.model;

/**
 * Singleton de session — partage l'utilisateur connecté entre tous les controllers.
 */
public class Session {

    private static Session instance;
    private User currentUser;

    private Session() {}

    public static Session getInstance() {
        if (instance == null) instance = new Session();
        return instance;
    }

    public User getCurrentUser() { return currentUser; }
    public void setCurrentUser(User user) { this.currentUser = user; }

    public boolean isLoggedIn() { return currentUser != null; }

    public void logout() { currentUser = null; }
}