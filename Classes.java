public class Classes {

    public static void main(String[] args) {
        Parent object = new Parent("Mpiima"); // creating the object. 
        // object.name = "Halima";
        String name = object.name;
        System.out.println(name);
    }
}

class Parent {
    public String name; // default value is null

    public Parent(String name) {
        // the current object's name is equal to Halima
        this.name = name; // this points to the current object
        // name = this.name;
        // name = null;
        // "Mpiima" = "Mpiima";
        // take what's on the right and assign it to what's on the left
    }
}

