public class MethodOverloading {
    int a = 3, b = 4;

    // void type method without any parameters to display the sum.
    public void sumNumber() {
        System.out.println(a + b);
    }

    // void type method with parameters.
    public void sumNumber(int a, int b) {
        System.out.println(a + b);
    }

    // void type merthod with 3 parameters.
    public void sumNumber(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    public static void main(String[] args) {
        MethodOverloading m = new MethodOverloading();
        System.out.println();
        m.sumNumber();
        m.sumNumber(2, 2);
        m.sumNumber(3, 3, 3);
    }
}
