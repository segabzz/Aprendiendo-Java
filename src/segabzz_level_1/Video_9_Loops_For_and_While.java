package segabzz_level_1;

import java.util.Scanner;

public class Video_9_Loops_For_and_While {
    public static void main(String[] args){

        /* LOOPS (FOR & WHILE) */

        // FOR (for)
        // Outputting all numbers from 0 to 100...
        for (int i = 0; i <= 100; i++){
            //System.out.println(i);
        }
        System.out.println("\n ------------------------------------ \n");
        // Outputting all numbers from 0 to 100 only uneven...
        for (int i = 0; i <=100; i++){
            if (i % 2 != 0){
               //System.out.println(i);
            }
        }

        System.out.println("\n ------------------------------------ \n");
        // Outputting all numbers from 0 to 100 only even...
        for (int i = 0; i <=100; i++){
            if (i % 2 == 0){
                //System.out.println(i);
            }
        }
        // Now output years between 1000 and 2000, but only leap years...
        for (int i = 1000; i <= 2000; i++){
            if (i % 4 == 0 && (i % 100 != 0 || i % 400 == 0)){ // Is dividable by 4 and by 100 not or by 400
                //System.out.println(i);
            }
        }

        // WHILE (while)
        // Example #1
        int health = 10;
        while (health > 0){
            System.out.println("Player health is " + health + " HP");
            health--; // This will substrate -1 each loop
        }

        System.out.println("\n ---------------------------- \n");

        // Example #2
        health = 10;
        while (health > 0){
            health--;
            if (health == 6){
                continue;
            }
            if (health == 2){
                break;
            }
            System.out.println("Player health is " + health + " HP");
        }

        //MY TRY
        Scanner scanner = new Scanner(System.in);
        System.out.println("Tell me your Psi:");
        int psi = scanner.nextInt();
        System.out.println("How much Psi your car use per second?");
        int usePsi = scanner.nextInt();
        //System.out.println("Tell me the time you think will last:");
        int seconds = 0;
        while (psi >= 0){
            System.out.println("Your Psi is: " + psi + " psi And your time is: " + seconds + "s");
            psi= psi - usePsi;
            seconds++;
            System.out.println(" You have used: " + usePsi + " psi");
        }

    }
}
