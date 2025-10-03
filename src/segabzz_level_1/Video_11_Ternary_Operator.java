package segabzz_level_1;

import java.util.Scanner;

public class Video_11_Ternary_Operator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        /* TERNARY OPERATOR */

        // "?" & ":"
        int health = 0;
        String status = "";
        System.out.println("Your current status is: " + status);

        if (health > 0) {
            status = "Alive";
        } else {
            status = "Non-Alive";
        }
        System.out.println("Your current status is: " + status);


        status = "";
        System.out.println("What's your health??");
        health = scanner.nextInt();
        status = health > 0 ? "Alive" : "Non-Alive"; // Ternary Operator :D
        System.out.println("Your current status is: " + status);

    }
}
