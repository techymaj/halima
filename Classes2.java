public class Classes2 {

    public static void main(String[] args) {
        Classes2 obj = new Classes2();
        A halima = new A();
        System.out.println(halima.whiteboards);
        System.out.println(obj.seats);
        C object = new C();
        object.countSeats();
        // Scanner scanner = new Scanner(System.in);
    }
    // public static int seats = 53; // static variable
    public int seats = 53; // instance variable
}

class C {
    public int students = 56;

    public void countSeats() {
        C object = new C();
        System.out.println("We have " + object.students + " students");
    }
}

class A {
    public int whiteboards = 23;
}