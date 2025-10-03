package segabzz_level_1;

import java.util.Scanner;

public class Video_8_IF_and_SWITCH {
    public static void main(String[] args){

        /* CONTROL FLOW (IF & SWITCH) */

        // EXAMPLE VIDEO
        Scanner scanner = new Scanner(System.in);
        System.out.println("How much health do you have?");
        int health = scanner.nextInt();
        boolean isAlive = health > 0;

        if(isAlive){
          System.out.println("You are still in the Game!");
        } else {
            System.out.println("You have lost the game!");
        }

        // MY TRY
        System.out.println("\nYour car has turbo??");
        boolean carHasTurbo = scanner.nextBoolean();

        int minPsi = 20;
        int maxPsI = 50;

        if (carHasTurbo){
            System.out.println("How much Psi has your car?");
            int psi = scanner.nextInt();
            boolean passPsi = psi >= minPsi;
            boolean maxPassPsi = psi >= maxPsI;
            if (maxPassPsi) {
                System.out.println("\nWHAT!! ARE YOU TRYING TO KILL US ALL??");
            }else {
                if (passPsi) {
                    System.out.println("You pass the psi criteria, but your car has a supercharged engine?");
                    boolean scdEngine = scanner.nextBoolean();
                    if (scdEngine) {
                        System.out.println("\nExcellent...wait...WHAT!! ARE YOU NUTS??");
                    } else {
                        System.out.println("\nExcellent you can compete! :D");
                    }
                } else {
                    System.out.println("Your car doesn't pass the psi criteria, but your car has a supercharged engine?");
                    boolean scdEngine = scanner.nextBoolean();
                    if (scdEngine) {
                        System.out.println("\nSo you can compete then :D");
                    } else {
                        System.out.println("\nYou can't compete, sorry! D:");
                    }
                }
            }
        } else {
            System.out.println("You don't have a Turbo, well your car has a supercharged engine?");
            boolean scdEngine = scanner.nextBoolean();
            if (scdEngine){
                System.out.println("\nYou can compete then :D");
            } else {
                System.out.println("\nYou can't compete, sorry! D:");
            }
        }

        // EXAMPLE #2 VIDEO with "else if"
        System.out.println("\nhow many points do you have?");
        int points = scanner.nextInt();

        if (points >= 100) {
            System.out.println("You passed with Honors!!");
        } else if (points >= 50) {
            System.out.println("You passed");
        } else {
            System.out.println("You failed!");
        }

        // SWITCH
        int level = 3;
        switch (level) {
            case 0: System.out.println("Level 0"); break;
            case 1: System.out.println("Level 1"); break;
            case 2: System.out.println("Level 2"); break;
            case 3: System.out.println("Level 3"); break;
            default: System.out.println("Level unknow"); break;
        }
    }
}
