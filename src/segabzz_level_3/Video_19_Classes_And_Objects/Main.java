package segabzz_level_3.Video_19_Classes_And_Objects;

public class Main {
    public static void main(String[] args){

        /* CLASSES AND OBJECTS */

        Dog bengie = new Dog("bengie.png", "Bengie", 8); // This how you create an object, depending on the constructor
        Dog jeremy = new Dog("jeremy.png", "Jeremy", 7);

        System.out.println("Bengie age is: " + bengie.age);
        System.out.println("Jeremy age is: " + jeremy.age);

        bengie.birthday(); //  This calls the method birthday in the Class Dog that is "age++", so sums 1 to the age

        System.out.println("Bengie age is: " + bengie.age);
        System.out.println("Jeremy age is: " + jeremy.age);

        bengie.age = 100;

        System.out.println("Bengie age is: " + bengie.age);
        System.out.println("Jeremy age is: " + jeremy.age);


    }
}
