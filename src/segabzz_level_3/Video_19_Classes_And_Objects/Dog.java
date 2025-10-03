package segabzz_level_3.Video_19_Classes_And_Objects;

public class Dog {
    // Instances
    public String picture;
    public String name;
    public int age;

    // Default constructor
    /*
    public Dog(){

    }
    */

    // Custom constructor
    public Dog(String picture, String name, int age){
        this.picture = picture; // Parameters
        this.name = name; // Parameters
        this.age = age; // Parameters
    }

    public void birthday(){
        age ++;
    }


}
