package org.example.model;

import javafx.beans.property.*;

public class User {

    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty nom = new SimpleStringProperty();
    private final StringProperty prenom = new SimpleStringProperty();
    private final IntegerProperty age = new SimpleIntegerProperty();

    public User() {}

    public User(String nom, String prenom, int age) {
        this.nom.set(nom);
        this.prenom.set(prenom);
        this.age.set(age);
    }

    public User(int id, String nom, String prenom, int age) {
        this.id.set(id);
        this.nom.set(nom);
        this.prenom.set(prenom);
        this.age.set(age);
    }

    // ID
    public int getId() { return id.get(); }
    public void setId(int id) { this.id.set(id); }
    public IntegerProperty idProperty() { return id; }

    // Nom
    public String getNom() { return nom.get(); }
    public void setNom(String nom) { this.nom.set(nom); }
    public StringProperty nomProperty() { return nom; }

    // Prenom
    public String getPrenom() { return prenom.get(); }
    public void setPrenom(String prenom) { this.prenom.set(prenom); }
    public StringProperty prenomProperty() { return prenom; }

    // Age
    public int getAge() { return age.get(); }
    public void setAge(int age) { this.age.set(age); }
    public IntegerProperty ageProperty() { return age; }

    @Override
    public String toString() {
        return prenom.get() + " " + nom.get() + " (" + age.get() + " ans)";
    }
}