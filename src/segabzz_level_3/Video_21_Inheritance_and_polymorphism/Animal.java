package segabzz_level_3.Video_21_Inheritance_and_polymorphism;

public class Animal {
    // Instances
    public String picture; // This is accessible and changeable because of "public"
    protected String name; // This is accessible in sub-classes and same packages! Because of "protected"
    private int age; // This accessible only within the class itself because of "private"

    public Animal(String picture, String name, int age){
        this.picture = picture; // Parameters
        this.name = name; // Parameters
        this.age = age; // Parameters
    }

    public void birthday(){
        age ++;
        System.out.println(name + " is celebrating their Birthday! They  turned " + age + "years old!");
    }

    public int getAge(){
        return age;
    }

    public void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years old");
        System.out.println("Image: " + picture);
        makeSound();
        System.out.println(" ");
    }

    public void makeSound(){
        System.out.println("Whatever Animal Sound make :p"); // This will appear if there is no class this case Cat or Dog
    }


}
