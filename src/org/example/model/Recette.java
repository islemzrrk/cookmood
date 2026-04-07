package org.example.model;

import javafx.beans.property.*;
import java.util.Arrays;
import java.util.List;

public class Recette {

    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty name = new SimpleStringProperty();
    private final ObjectProperty<Mood> mood = new SimpleObjectProperty<>();
    private final ObjectProperty<Weather> weather = new SimpleObjectProperty<>();
    private final StringProperty ingredientsRaw = new SimpleStringProperty(); // stocké comme "a,b,c"
    private final StringProperty instructions = new SimpleStringProperty();
    private final StringProperty type = new SimpleStringProperty();
    private final BooleanProperty alcool = new SimpleBooleanProperty();

    public Recette() {}

    public Recette(String name, Mood mood, Weather weather,
                   List<String> ingredients, String instructions,
                   String type, boolean alcool) {
        this.name.set(name);
        this.mood.set(mood);
        this.weather.set(weather);
        this.ingredientsRaw.set(String.join(",", ingredients));
        this.instructions.set(instructions);
        this.type.set(type);
        this.alcool.set(alcool);
    }

    public Recette(int id, String name, Mood mood, Weather weather,
                   String ingredientsRaw, String instructions,
                   String type, boolean alcool) {
        this.id.set(id);
        this.name.set(name);
        this.mood.set(mood);
        this.weather.set(weather);
        this.ingredientsRaw.set(ingredientsRaw);
        this.instructions.set(instructions);
        this.type.set(type);
        this.alcool.set(alcool);
    }

    // ID
    public int getId() { return id.get(); }
    public void setId(int id) { this.id.set(id); }
    public IntegerProperty idProperty() { return id; }

    // Name
    public String getName() { return name.get(); }
    public void setName(String name) { this.name.set(name); }
    public StringProperty nameProperty() { return name; }

    // Mood
    public Mood getMood() { return mood.get(); }
    public void setMood(Mood mood) { this.mood.set(mood); }
    public ObjectProperty<Mood> moodProperty() { return mood; }

    // Weather
    public Weather getWeather() { return weather.get(); }
    public void setWeather(Weather weather) { this.weather.set(weather); }
    public ObjectProperty<Weather> weatherProperty() { return weather; }

    // Ingredients (List)
    public List<String> getIngredients() {
        String raw = ingredientsRaw.get();
        if (raw == null || raw.isBlank()) return List.of();
        return Arrays.asList(raw.split(","));
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredientsRaw.set(String.join(",", ingredients));
    }

    // IngredientsRaw (pour BDD et TableView)
    public String getIngredientsRaw() { return ingredientsRaw.get(); }
    public void setIngredientsRaw(String raw) { this.ingredientsRaw.set(raw); }
    public StringProperty ingredientsRawProperty() { return ingredientsRaw; }

    // Instructions
    public String getInstructions() { return instructions.get(); }
    public void setInstructions(String instructions) { this.instructions.set(instructions); }
    public StringProperty instructionsProperty() { return instructions; }

    // Type
    public String getType() { return type.get(); }
    public void setType(String type) { this.type.set(type); }
    public StringProperty typeProperty() { return type; }

    // Alcool
    public boolean isAlcool() { return alcool.get(); }
    public void setAlcool(boolean alcool) { this.alcool.set(alcool); }
    public BooleanProperty alcoolProperty() { return alcool; }

    @Override
    public String toString() { return name.get(); }
}