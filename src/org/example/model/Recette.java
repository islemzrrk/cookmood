package org.example.model;

import java.util.List;

public class Recette {

    private String name;
    private Mood mood;
    private Weather weather;
    private List<String> ingredients;
    private String instructions;
    private String type;
    private boolean alcool;

    public Recette(String name, Mood mood, Weather weather,
                   List<String> ingredients,
                   String instructions,
                   String type,
                   boolean alcool) {

        this.name = name;
        this.mood = mood;
        this.weather = weather;
        this.ingredients = ingredients;
        this.instructions = instructions;
        this.type = type;
        this.alcool = alcool;
    }

    public String getName() { return name; }
    public Mood getMood() { return mood; }
    public Weather getWeather() { return weather; }
    public List<String> getIngredients() { return ingredients; }
    public String getInstructions() { return instructions; }
    public String getType() { return type; }
    public boolean isAlcool() { return alcool; }
}