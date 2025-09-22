//Name of project: Ashesi Premier League
//Author: Divine Uwase Ingabire
//Date created: 19th September 2025
//Purpose: Build a Java program that register players, track their statistics,
// and help coaches decide who plays based on performance and eligibility,
// position, and lineup conditions.

import java.util.Scanner;
public class PlayerSelection {
    public static void main(String[] args) {
        String name;
        byte age;
        float height;
        float weight;
        byte jerseyNumber;
        String position;
        String eligibility = "";
        String attacker;
        String lineup;
        String finalDecision;
        String category;

        System.out.println("Enter player details");
        Scanner k = new Scanner(System.in);
        System.out.print("Name: ");
        name = k.nextLine();
        System.out.print("Age: ");
        age = k.nextByte();
        System.out.print("Height(in meters): ");
        height = k.nextFloat();
        System.out.print("Weight(in pounds): ");
        weight = k.nextFloat();
        System.out.print("Jersey Number: ");
        jerseyNumber = k.nextByte();

        //Conversion of weight and height
        final float pound = 0.45359237f;
        final float meter = 100;
        weight = (int) (weight * pound);
        height = (int) (height * meter);

        //Checking eligibility to play
        if (age >= 18 && age <= 35 && weight < 90){
            eligibility= "Eligible";
        }
        else if (age < 18){
            eligibility= "Not eligible. The player is too young";
        }
        else if (age > 35){
            eligibility= "Not eligible. The player is too old";
        }
        else if (weight >= 90){
            eligibility= "Not eligible. The player is overweight";
        }

        // Categorizing players by age
        if (age < 20){
            category = "Rising star";
        }
        else if (age <= 30) {
            category = "Prime player";
        }
        else {
            category = "Veteran";
        }
        // Determining position and  based on jersey number
        position = switch (jerseyNumber) {
            case 1 -> "Goalkeeper";
            case 2, 5 -> "Defender";
            case 6, 8 -> "Midfielder";
            case 7, 11 -> "Winger";
            case 9 -> "Striker";
            case 10 -> "Playmaker";
            default -> "Player's position not known";
        };

        //Determining whether it is attacker jersey or not
        attacker = (jerseyNumber == 7 || jerseyNumber == 9 ||
                jerseyNumber == 10 || jerseyNumber == 11) ? "Yes" : "No";

        //Lineup decision
        if (age >=20  && age <= 30){
            if (weight < 80){
                lineup= "starting lineup";
            }
            else{
                lineup= "Bench";
            }
        }
        else{
            lineup= "Bench";
        }
        // Final decision
        finalDecision=(age >= 18 && age <= 35 && weight < 90) ?
                "Play":"Rest";

        //Printing the player report
        System.out.println("            Player report:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age+" ("+category+") ");
        System.out.println("Height: " + height + " cm");
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Jersey: " + jerseyNumber);
        System.out.println("Position: " + position);
        System.out.println("Attacker jersey: " + attacker);
        System.out.println("Eligibility:"+ eligibility);
        System.out.println("Lineup decision:"+ lineup);
        System.out.println("Final decision:"+ finalDecision);

        //Unwanted fall-through demo: This is a switch case with no breaks to demonstrate an unwanted fall-through
        // where it prints multiple positions casing logic error
        switch (jerseyNumber) {
            case 1:
                System.out.println("Goalkeeper");
            case 2:
                System.out.println("Defender");
            case 5:
                System.out.println("Defender");
                break;
            case 6:
                System.out.println("Midfielder");
            case 7:
                System.out.println("Winger");
            case 8:
                System.out.println("Midfielder");
                break;
            case 9:
                System.out.println("Striker");
            case 10:
                System.out.println("Playmaker");
                break;
            case 11:
                System.out.println("Winger");
                break;
            default:
                System.out.println("“Player position not known");
        }
    }
}
