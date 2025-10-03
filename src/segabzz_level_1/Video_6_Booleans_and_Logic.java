package segabzz_level_1;

import java.util.Scanner;

public class Video_6_Booleans_and_Logic {
    public static void main(String[] args){
        /* BOOLEANS & LOGIC */

        //Booleans are either true(1) or false(0)
        boolean myWifeDoesLoveMe = true;
        boolean myWifeDoesNotLoveMe = false;

        System.out.println("My beautiful wife loves me? " + myWifeDoesLoveMe);
        System.out.println("My beautiful wife loves me? " + myWifeDoesNotLoveMe);

        boolean isCreative = false;
        System.out.println("\nPlayer is in creative mode?: " + isCreative);

        // COMPARISONS (< <= >= > == !=)
        /*
         *      <    :   Smaller
         *      <=   :   Smaller than
         *      >=   :   Bigger than
         *      >    :   Bigger
         *      ==   :   Equals
         *      !=   :   Not Equals
         */
        Scanner scanner = new Scanner(System.in);

        // MY TRY
        int minAgePass = 18;
        int maxAgePass = 30;
        System.out.println("\nPlease tell me your age: ");
        int age = scanner.nextInt();
        boolean oldEnough = age >= minAgePass;
        boolean tooOld = age >= maxAgePass;
        boolean pass = oldEnough != tooOld;
        boolean notPass = oldEnough == tooOld;
        System.out.println("\nYou are: " + age + " years old" +"\nOld enough: "+ oldEnough + " \nToo old: " + tooOld );
        System.out.println("\nSo you pass?: " + pass + "\nOr you don't pass?: " + notPass);
        System.out.println("\nSo, yo did not pass, hmmm, let me see what can I do for you");
        System.out.println("Make offer for a bribe: ");
        int bribe = scanner.nextInt();
        int correctBribe = 2000;
        boolean acceptedBribe = bribe >= correctBribe;
        System.out.println("\nYou think I'm some kind of pathetic guard?");
        System.out.println("Your bribe pass?: " + acceptedBribe);

        //EXAMPLE VIDEO
        int age1 = 28;
        int age2 = 31;
        boolean permissionToPass = age1 >= minAgePass;
        boolean permissionNotToPass = age2 <= maxAgePass;
        System.out.println("\nYou are allowed to pass: " + permissionToPass + " \nBut your friend has permission to pass: " + permissionNotToPass);


        // LOGIC (AND OR NOT)

        /*
        *   AND = &&
        *   OR  = ||
        *   NOT = !
        */

        //ANOTHER TRY WITH && (AND)
        System.out.println("\nYour car has Turbo?");
        boolean carWithTurbo = scanner.nextBoolean();
        System.out.println("\nWhat is the Psi in your car?:");
        int psi = scanner.nextInt();

        int minPsi = 20;
        int maxPsi = 50;

        boolean canPassCar = carWithTurbo && psi >= minPsi && psi <= maxPsi;

        System.out.println("\nYou will compete: " + canPassCar);

        // VIDEO EXAMPLE
        System.out.println("\nWhat is your age?");
        int ageV = scanner.nextInt();
        System.out.println("Put true or false that you are from México");
        boolean isMexican = scanner.nextBoolean();

        int mexDrinkingAge = 18;
        int usDrinkingAge  = 21;

        // EXERCISE
        boolean canDrink = isMexican && ageV >= mexDrinkingAge || !isMexican && ageV >= usDrinkingAge;
        System.out.println("Can you drink? " + canDrink);

    }
}
