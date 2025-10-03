package exercises;

import java.util.Scanner;

public class Exercise_2 {
    public static void main(String[] args){
        /* EXERCISE 2 */

        /* CALCULATOR V2 !!
        *
        *  Create a Calculator similar to the first exercise!
        *  However, this time use at least two custom methods (one for evaluating the operation and one for continuing)!
        *
        *  Additionally, make sure if a Dividing by 0 would happen, you catch that and just return a 0 instead!
        *
        * */

        // LET'S GO!!!

        operations();
    }

    public static void operations(){
        Scanner scanner = new Scanner(System.in);
        int x, y;

        System.out.println("""
                    \nWelcome again to SGZZ Calculator V2!!
                    
                    1.- Addition
                    2.- Substraction
                    3.- Multiplication
                    4.- Division
                    
                    5.- EXIT CALCULATOR
                    
                    Please choose a number for the operation that you want to do:""");

        int selection = scanner.nextInt();

        if (selection >= 5){
            again(selection);
        }

        System.out.println("Please write the first number:");
        x = scanner.nextInt();
        System.out.println("Please write the second number:");
        y = scanner.nextInt();

        if (selection == 1){
            System.out.println("\nAddition(+) of: " + x + " + " + y +  " = " + (x + y));
        } else if (selection == 2){
            System.out.println("\nSubstraction(-) of: " + x + " - " + y +  " = " + (x - y));
        } else if (selection == 3){
            System.out.println("\nMultiplication(*) of: " + x + " * " + y +  " = " + (x * y));
        } else if (selection == 4){
            int div = x / y;
            if (div == 0){
             System.out.println("\nDivision(/) is 0, always, BUT if you want to know in decimal it is: " + (double)x / y);
            }else {
                System.out.println("\nDivision(/) of: " + x + " / " + y +  " = " + (x / y));
            }
        }
        again(selection);
    }

    public static void again(int selection){
        for (int i = 0; i < selection; i++){
            if (selection > 4){
                System.out.println("\nThank you for using SGZZ Calculator V2 :D");
                System.exit(selection);
            } else {
                operations();
            }
        }
    }
}