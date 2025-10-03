package segabzz_level_1;

import java.util.Scanner;

public class Video_13_String_and_String_Methods {
    public static void main(String[] args){

        /* STRING & STRING METHODS */

        String name = "segabzz_level_1";
        String occupation = "Youtube";

        occupation = occupation + "r"; // Concatenation

        System.out.println("My name is " + name + " and I'm a " + occupation);

        String sentence = "Normal Case: Hello my love, how are you??";
        System.out.println(sentence);

        //Upper and Lower Case
        System.out.println("Lower Case: " + sentence.toLowerCase());
        System.out.println("Upper Case: " + sentence.toUpperCase());

        // Contain
        System.out.println("Does it contain \"Howdy\": " + sentence.contains("Howdy"));

        // Replacing
        System.out.println(sentence.replace("Hello", "Howdy"));

        // charAt
        System.out.println(sentence.charAt(7));

        // Original String is not modified
        System.out.println(sentence);

        Scanner scanner = new Scanner(System.in);
        //System.out.println("Please write the word 'Hello':");

        //String test = scanner.next();

        //System.out.println("Did you write it right?: "+ test.equals("Hello"));

        while (true){
            System.out.println("\nPlease write the word 'Hello':");

            String test = scanner.next();

            if(test.equals("Hello")){
                System.out.println("\nCongratulations, you are free to go :D");
                break;
            } else {
                System.out.println("\nYou didn't write right, try again D:");
            }
        }

        while (true){
            System.out.println("\nMarifer, tu novia, tu esposa, te ama más? Si o No son las respuestas que se aceptan nada mas jeje");

            String teAmo = scanner.next();

            if(teAmo.equals("No")){
                System.out.println("\n¡¡Exactamente!!...SUPER BS, MARIFER SIEMPRE TE AMARA MÁS, TÚ ESTÁS CHIQUITO");
                break;
            } else if (teAmo.equals("Si")) {
                System.out.println("\nMMMMMM no creo, a ver intenta de nuevo");
            }


        }

    }
}
