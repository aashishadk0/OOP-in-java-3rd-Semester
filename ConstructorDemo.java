public class ConstructorDemo {
    public ConstructorDemo() {
        System.out.println("\nThis is first constructor without any parameters.");
    }

    public ConstructorDemo(int a) {
        System.out.println("\nThe number you passed in runtime is " + a);
    }

    public static void main(String[] args) {
        ConstructorDemo cd1 = new ConstructorDemo();
        ConstructorDemo cd2 = new ConstructorDemo(23);
    }
}
