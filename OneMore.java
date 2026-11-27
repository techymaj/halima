public class OneMore {

    public static void main(String[] args) {
        A obj = new A();
        obj.name = "One More Class"; // assign a value to a constant attr
        String name = obj.name;
        System.out.println(name);
    }
}

class A {
    public String name = "One More";
}