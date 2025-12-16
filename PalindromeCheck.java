import java.util.*;

//Program to check whether a number is palindrome or not.
public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter your number: ");
        int num = sc.nextInt();
        sc.close();
        PalindromeCheck pc = new PalindromeCheck();
        pc.isPalindrome(num);
    }

    public void isPalindrome(int n) {
        int number = n;
        int rev = 0;
        while (n != 0) {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n = n / 10;
        }
        System.out.println();
        if (number == rev)
            System.out.println(number + " is a palindrome number.");
        else
            System.out.println(number + " is not a palindrome number.");
    }
}
