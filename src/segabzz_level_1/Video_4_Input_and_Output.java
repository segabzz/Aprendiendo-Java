package segabzz_level_1;

import java.util.Scanner;

public class Video_4_Input_and_Output {
    public static void main(String[] args) {
        /* INPUT & OUTPUT */

        /* OUTPUT */
        System.out.println("Hello World");

        int life = 28;
        System.out.println(life);

        int grade = 90;
        System.out.println("Your grade is " + grade);

        /* INPUT */
        //Declare to import Scanner function to the code
        Scanner scanner = new Scanner(System.in);
        //Integer
        System.out.println("Please enter your age: ");
        int number = scanner.nextInt(); //IT HAS TO BE A NUMBER!!! Because of ".nextInt()"
        System.out.println("You are " + number + " years old");

        //String
        scanner.nextLine();//You need to put this in order to not break the order of the program, thanks to .nextInt we need to reset the .next function
        System.out.println("What is your name?: ");
        String input = scanner.nextLine();//This will lead us to write something with spaces, like a sentence
        System.out.println("You are " + "¡" +input + "!");
    }
}
