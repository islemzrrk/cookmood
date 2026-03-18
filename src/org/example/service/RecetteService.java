package org.example.service;

import org.example.model.*;

import java.util.*;

public class RecetteService {

    private List<Recette> recettes;

    public RecetteService(List<Recette> recettes){
        this.recettes = recettes;
    }

    public int calculerScore(Recette r, List<String> userIngredients){

        int match = 0;

        for(String ing : r.getIngredients()){
            if(userIngredients.contains(ing)){
                match++;
            }
        }

        return match;
    }

    public List<Recette> recommanderRecettes(
            Mood mood,
            Weather weather,
            List<String> userIngredients,
            int age){

        List<Recette> result = new ArrayList<>();
        boolean alcoolBloque = false;

        for(Recette r : recettes){

            if(r.isAlcool() && age <= 18){
                alcoolBloque = true;
                continue;
            }

            if(r.getMood() == mood && r.getWeather() == weather){

                int score = calculerScore(r,userIngredients);

                if(score > 0){
                    result.add(r);
                }
            }
        }

        result.sort((r1, r2) ->
                calculerScore(r2,userIngredients)
                        - calculerScore(r1,userIngredients)
        );

        if(alcoolBloque){
            System.out.println("\n Recettes avec alcool ignorées (âge < 18)");
        }

        return result;
    }
}