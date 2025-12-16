
//Program to print multiplication table of a given number using for loop.
import java.util.*;

class MultiplicationTable {
    public void number(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + n * i);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MultiplicationTable mt = new MultiplicationTable();
        System.out.print("\nEnter your number: ");
        int num = sc.nextInt();
        sc.close();
        mt.number(num);
    }
}