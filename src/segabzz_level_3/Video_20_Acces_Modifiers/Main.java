package segabzz_level_3.Video_20_Acces_Modifiers;

public class Main {
    public static void main(String[] args){

        /* ACCESS MODIFIERS */

        Dog bengie = new Dog("bengie.png", "Bengie", 8); // This how you create an object, depending on the constructor
        Dog jeremy = new Dog("jeremy.png", "Jeremy", 7);

        System.out.println("Bengie age is: " + bengie.getAge());
        System.out.println("Jeremy age is: " + jeremy.getAge());

        bengie.birthday(); //  This calls the method birthday in the Class Dog that is "age++", so sums 1 to the age

        System.out.println("Bengie age is: " + bengie.getAge());
        System.out.println("Jeremy age is: " + jeremy.getAge());

        System.out.println("How many dogs are here?: " + Dog.howManyDogsAre);

        Dog menji = new Dog("menji.png", "Menji", 2);

        System.out.println("How many dogs are here?: " + Dog.howManyDogsAre);

    }
}
