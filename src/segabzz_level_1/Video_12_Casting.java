package segabzz_level_1;

public class Video_12_Casting {
    public static void main(String[] args){

        /* CASTING */
        // Turning one Data Type into another
        int health = 10;
        float damage = 1.5f;

        // int result = health - damage
        float resultFloat = health  - damage;
        System.out.println("Result: " + resultFloat);

        int resultInteger = health - (int)damage;
        System.out.println("Result: " + resultInteger); // damage it's converted from 1.5 to 1 because of the (int) so 10 - 1 = 9

        resultInteger = (int)((float)health - damage);
        System.out.println("Result: " + resultInteger); // health is now a float so is 10 - 1.5 = 8.5 then converted to an int '8'

        String point = "100";
        System.out.println("Result: " + point + 5); // It will only put the '5' because of the println = 1005

        int result = Integer.parseInt(point) + 5; // Here the + 5 will be added to the 100 of the String because of the casting 'Integer.parseInt'
        System.out.println("Result: " + result); // 100 + 5 = 105

    }
}
