package org.example;

import org.example.model.*;
import org.example.data.RecetteData;
import org.example.service.RecetteService;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== MOODCOOK ===");

        System.out.print("Nom : ");
        String nom = scanner.nextLine();

        System.out.print("Prenom : ");
        String prenom = scanner.nextLine();

        System.out.print("Age : ");
        int age = scanner.nextInt();
        scanner.nextLine();

        User user = new User(nom,prenom,age);

        System.out.println("\nMood (HAPPY SAD STRESSED TIRED ANGRY):");
        Mood mood = Mood.valueOf(scanner.nextLine().toUpperCase());

        System.out.println("\nWeather (SUNNY HOT RAINY CLOUDY SNOWY):");
        Weather weather = Weather.valueOf(scanner.nextLine().toUpperCase());

        System.out.println("\nIngredients :");
        String input = scanner.nextLine();


        List<String> ingredients =
                Arrays.stream(input.split(","))
                        .map(String::trim)
                        .toList();

        RecetteService service =
                new RecetteService(RecetteData.getRecettes());

        List<Recette> recettes =
                service.recommanderRecettes(
                        mood,
                        weather,
                        ingredients,
                        user.getAge()
                );

        if(recettes.isEmpty()){
            System.out.println("\n Aucune recette trouvée.");
        } else {

            System.out.println("\n Recettes recommandées :\n");

            for(Recette r : recettes){

                int score = service.calculerScore(r,ingredients);

                System.out.println("🍽️ " + r.getName());
                System.out.println("Score : " + score);
                System.out.println("Type : " + r.getType());
                System.out.println("Ingredients : " + r.getIngredients());
                System.out.println("Instructions : " + r.getInstructions());
                System.out.println("-----------------------------");
            }
        }
    }
}