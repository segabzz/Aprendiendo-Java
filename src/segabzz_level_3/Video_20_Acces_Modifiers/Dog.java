package segabzz_level_3.Video_20_Acces_Modifiers;

public class Dog {
    // Instances
    public String picture; // This is accessible and changeable because of "public"
    protected String name; // This is accessible in sub-classes and same packages! Because of "protected"
    private int age; // This accessible only within the class itself because of "private"

    // Default constructor
    /*
    public Dog(){
    }
    */

    public static int howManyDogsAre = 0;

    // Custom constructor
    public Dog(String picture, String name, int age){
        this.picture = picture; // Parameters
        this.name = name; // Parameters
        this.age = age; // Parameters

        howManyDogsAre++;
    }

    public void birthday(){
        age ++;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }

}
