package segabzz_level_3.Video_21_Inheritance_and_polymorphism;

public class Main {
    public static void main(String[] args){

        /* ACCESS MODIFIERS */

        Animal finn = new Dog("finn.png", "Finn", 6); // This how you create an object, depending on the constructor
        Animal benji = new Dog("benji.png", "Benji", 2);

        Animal micha = new Cat("micha.png", "Micha", 6);

        System.out.println("Finn age is: " + finn.getAge());
        System.out.println("Benji age is: " + benji.getAge());

        finn.birthday(); //  This calls the method birthday in the Class Dog that is "age++", so sums 1 to the age

           System.out.println("Finn age is: " + finn.getAge() + " years old");
        System.out.println("Micha age is: " + benji.getAge() + " years old\n");
        System.out.println("Benji age is: " + benji.getAge() + " years old");

        benji.displayInfo();
        micha.displayInfo();
        finn.displayInfo();

    }
}
