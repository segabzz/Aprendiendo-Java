package exercises;

import java.util.Scanner;

public class Exercise_1 {
    public static void main(String[] args){
        /* EXERCISE 1: Easy Calculator
        *
        * Create a Calculator that runs multiple times until you manually break out of it.
        * You should read the operation first, then read the first and second number.
        *
        * Depending on the operation chosen, you then have to return a different result.
        * You can do this with if statements or a switch statement.
        *
        * Please note that when reading in a String, you want to use scanner.next()
        * And when comparing strings you want to use:
        * String s = "something";
        * s.equals("something");
        * and not ==
        *
        * After the result has been output, ask the user if they want to continue, if not end the program!
        *
        * */

        //Let's see what's going to happen (a ver que sale)
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nWelcome to 'SGZZ' Calculator");
        System.out.println("\nIn this calculator you can do addition, substraction, multiplication and division ONLY with two numbers");
        System.out.println("\nDo you want to use the calculator? Write 'true' or 'false' to continue");
        boolean calculator = scanner.nextBoolean();


        if (calculator){
            System.out.println("""
                \nWhat do you want to do:
                
                1.- Addition
                2.- Substraction
                3.- Multiplication
                4.- Division
                5.- Exit Calculator
                
                Write a number to do the operation that you want:""");

            for (int operation = 0; operation <=5; operation++){
                operation = scanner.nextInt();
                if (operation == 1) {
                    System.out.println("\nYou choose Addition \nPlease write the first number:");
                    int n1 = scanner.nextInt();
                    System.out.println("Now, please write the second number:");
                    int n2 = scanner.nextInt();
                    int result = n1 + n2;
                    System.out.println("Result: " + result);
                    System.out.println("\nDo you want to continue using the Calculator? ");
                    calculator = scanner.nextBoolean();
                    if (!calculator){
                        System.out.println("\nThank you for using 'SGZZ' calculator :D");
                        System.exit(operation);
                    }

                    System.out.println("""
                    \nWhat do you want to do:
                    
                    1.- Addition
                    2.- Substraction
                    3.- Multiplication
                    4.- Division
                    5.- Exit Calculator
                    
                    Write a number to do the operation that you want:""");

                } else if (operation == 2) {
                        System.out.println("\nYou choose Substraction \nPlease write the first number:");
                        int n1 = scanner.nextInt();
                        System.out.println("Now, please write the second number:");
                        int n2 = scanner.nextInt();
                        int result = n1 - n2;
                        System.out.println("Result: " + result);
                        System.out.println("\nDo you want to continue using the Calculator? ");
                        calculator = scanner.nextBoolean();
                        if (!calculator){
                            System.out.println("\nThank you for using 'SGZZ' calculator :D");
                            System.exit(operation);
                        }

                        System.out.println("""
                        \nWhat do you want to do:
                        
                        1.- Addition
                        2.- Substraction
                        3.- Multiplication
                        4.- Division
                        5.- Exit Calculator
                        
                        Write a number to do the operation that you want:""");

                } else if (operation == 3){
                        System.out.println("\nYou choose Multiplication \nPlease write the first number:");
                        int n1 = scanner.nextInt();
                        System.out.println("Now, please write the second number:");
                        int n2 = scanner.nextInt();
                        int result = n1 * n2;
                        System.out.println("Result: " + result);
                        System.out.println("\nDo you want to continue using the Calculator? ");
                        calculator = scanner.nextBoolean();
                        if (!calculator){
                            System.out.println("\nThank you for using 'SGZZ' calculator :D");
                            System.exit(operation);
                        }

                        System.out.println("""
                        \nWhat do you want to do:
                        
                        1.- Addition
                        2.- Substraction
                        3.- Multiplication
                        4.- Division
                        5.- Exit Calculator
                        
                        Write a number to do the operation that you want:""");

                } else if (operation == 4){
                        System.out.println("\nYou choose Division \nPlease write the first number:");
                        float n1 = scanner.nextFloat();
                        System.out.println("Now, please write the second number:");
                        float n2 = scanner.nextFloat();
                        float result = n1 / n2;
                        System.out.println("Result: " + result);
                        System.out.println("\nDo you want to continue using the Calculator? ");
                        calculator = scanner.nextBoolean();
                        if (!calculator){
                            System.out.println("\nThank you for using 'SGZZ' calculator :D");
                            System.exit(operation);
                        }

                        System.out.println("""
                        \nWhat do you want to do:
                        
                        1.- Addition
                        2.- Substraction
                        3.- Multiplication
                        4.- Division
                        5.- Exit Calculator
                        
                        Write a number to do the operation that you want:""");
                } else if (operation == 5){
                    System.out.println("\nThank you for using 'SGZZ' calculator :D");
                    System.exit(operation);
                }
            }
        }else {
            System.out.println("\nThank you for using 'SGZZ' calculator :D");
        }
    }
}