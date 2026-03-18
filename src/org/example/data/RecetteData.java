package org.example.data;

import org.example.model.*;

import java.util.*;

public class RecetteData {

    public static List<Recette> getRecettes(){

        List<Recette> recettes = new ArrayList<>();

            recettes.add(new Recette(
                    "Chicken Rice",
                    Mood.HAPPY,
                    Weather.SUNNY,
                    List.of("chicken","rice","tomato"),
                    "Cook rice then add chicken.",
                    "meal",
                    false
            ));

            recettes.add(new Recette(
                    "Grilled Fish",
                    Mood.HAPPY,
                    Weather.SUNNY,
                    List.of("fish","lemon","salt"),
                    "Grill fish with lemon.",
                    "meal",
                    false
            ));

            recettes.add(new Recette(
                    "Fruit Snack",
                    Mood.TIRED,
                    Weather.HOT,
                    List.of("apple","banana"),
                    "Mix fruits.",
                    "snack",
                    false
            ));

            recettes.add(new Recette(
                    "Ice Cream",
                    Mood.HAPPY,
                    Weather.HOT,
                    List.of("milk","sugar","vanilla"),
                    "Freeze mixture.",
                    "snack",
                    false
            ));

            recettes.add(new Recette(
                    "Tomato Soup",
                    Mood.SAD,
                    Weather.RAINY,
                    List.of("tomato","water","salt"),
                    "Boil and blend.",
                    "meal",
                    false
            ));

            recettes.add(new Recette(
                    "Hot Chocolate",
                    Mood.STRESSED,
                    Weather.CLOUDY,
                    List.of("milk","cocoa","sugar"),
                    "Heat milk and add cocoa.",
                    "snack",
                    false
            ));

            recettes.add(new Recette(
                    "Pancakes",
                    Mood.HAPPY,
                    Weather.CLOUDY,
                    List.of("flour","milk","egg"),
                    "Mix and cook in pan.",
                    "meal",
                    false
            ));

            recettes.add(new Recette(
                    "Omelette",
                    Mood.TIRED,
                    Weather.SUNNY,
                    List.of("egg","cheese","salt"),
                    "Cook eggs with cheese.",
                    "meal",
                    false
            ));

            recettes.add(new Recette(
                    "Pizza",
                    Mood.HAPPY,
                    Weather.CLOUDY,
                    List.of("flour","cheese","tomato"),
                    "Bake pizza.",
                    "meal",
                    false
            ));

            recettes.add(new Recette(
                    "Burger",
                    Mood.ANGRY,
                    Weather.HOT,
                    List.of("bread","meat","cheese"),
                    "Assemble burger.",
                    "meal",
                    false
            ));

            recettes.add(new Recette(
                    "Salad",
                    Mood.TIRED,
                    Weather.SUNNY,
                    List.of("lettuce","tomato","cucumber"),
                    "Mix vegetables.",
                    "meal",
                    false
            ));

            recettes.add(new Recette(
                    "Fried Rice",
                    Mood.HAPPY,
                    Weather.HOT,
                    List.of("rice","egg","carrot"),
                    "Fry rice with vegetables.",
                    "meal",
                    false
            ));

            recettes.add(new Recette(
                    "Tea",
                    Mood.STRESSED,
                    Weather.RAINY,
                    List.of("water","tea","sugar"),
                    "Boil water and add tea.",
                    "snack",
                    false
            ));

            recettes.add(new Recette(
                    "Coffee",
                    Mood.TIRED,
                    Weather.CLOUDY,
                    List.of("coffee","water","sugar"),
                    "Prepare coffee.",
                    "snack",
                    false
            ));

            recettes.add(new Recette(
                    "Chocolate Cake",
                    Mood.SAD,
                    Weather.CLOUDY,
                    List.of("flour","cocoa","egg"),
                    "Bake cake.",
                    "meal",
                    false
            ));

            recettes.add(new Recette(
                    "Spaghetti",
                    Mood.HAPPY,
                    Weather.SUNNY,
                    List.of("pasta","tomato","meat"),
                    "Cook pasta with sauce.",
                    "meal",
                    false
            ));

            // recettes avec alcool

            recettes.add(new Recette(
                    "Wine Pasta",
                    Mood.HAPPY,
                    Weather.CLOUDY,
                    List.of("pasta","wine","cheese"),
                    "Cook pasta with wine sauce.",
                    "meal",
                    true
            ));

            recettes.add(new Recette(
                    "Mojito",
                    Mood.HAPPY,
                    Weather.HOT,
                    List.of("mint","lime","rum"),
                    "Mix ingredients.",
                    "snack",
                    true
            ));

            recettes.add(new Recette(
                    "Beer Chicken",
                    Mood.ANGRY,
                    Weather.SUNNY,
                    List.of("chicken","beer","spices"),
                    "Cook chicken with beer.",
                    "meal",
                    true
            ));

            recettes.add(new Recette(
                    "Mulled Wine",
                    Mood.STRESSED,
                    Weather.SNOWY,
                    List.of("wine","sugar","spices"),
                    "Heat wine with spices.",
                    "snack",
                    true
            ));

            return recettes;
        }

    }
