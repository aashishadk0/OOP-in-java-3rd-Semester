import java.util.Scanner;

public class ReverseNumber {
    public static void reverseNumber(int n) {
        int rev = 0;
        int num = n;
        while (n != 0) {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n /= 10;
        }
        System.out.println("Reverse of " + num + " is " + rev);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter your number.");
        int num = sc.nextInt();
        sc.close();
        reverseNumber(num);
    }
}
