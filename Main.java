public class Main {

    public static void main(String[] args) {
        // greet();
        Main object = new Main();
        int result = object.add(3, 4);
        System.out.println(result);
    }

    public static void greet() {
        System.out.println("Good afternoon!");
        // return;
    }

    public int add(int x, int y) {
        return x + y;
    }
}