package segabzz_level_1;

public class Video_5_Integers_and_Math {
    public static void main(String[] args){

        /* Integers(int) % Math */
        int a = 100;
        int b = 200;

        // ADDITION
        int sum = a + b;
        System.out.println("The addition of 'a + b' is = " +sum);

        // SUBTRACTION
        int sub = a - b;
        System.out.println("The subtraction of 'a - b' is = " + sub);

        // MULTIPLICATION
        int mult = a * b;
        System.out.println("The multiplication of 'a * b' is = " + mult);

        // DIVISION
        int div = a / b;
        System.out.println("The division of 'a / b' is = " + div);

        div = b /a;
        System.out.println("The division of 'b / a' is = " + div);

        // REMAINDER (MODULO)
        int remainder = 100 % 2;
        System.out.println("Remaining from 100/2 is = " + remainder);

        remainder = 100 % 3;
        System.out.println("Remaining from 100/3 is = " + remainder);

        remainder = 100 % 4;
        System.out.println("Remaining from 100/4 is = " + remainder);

        // SOME MATH METHODS
        System.out.println("Absolute of -100: " + Math.abs(-100));

        System.out.println("Rounding of 1.23 with '.ceil': " + Math.ceil(1.01)); //Rounding Up
        System.out.println("Rounding of 1.23 with '.round': " + Math.round(1.2385318135218432158)); //Rounding
        System.out.println("Rounding of 1.23 with '.floor': " + Math.floor(1.99)); //Rounding Down

        System.out.println("Maximum between 28 and 280: "+ Math.max(28, 280));
        System.out.println("Minimum between 28 and 280: "+ Math.min(28, 280));

    }
}
