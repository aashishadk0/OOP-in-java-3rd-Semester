import java.util.Scanner;

public class PrimeCompositeCheck {
    public static void PrimeCheck(int n) {
        int flag = 0;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                System.out.println(n + " is a Composite number.");
                flag++;
                break;
            }
        }
        if (flag == 0) {
            System.out.println(n + " is a Prime number.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter any number: ");
        int num = sc.nextInt();
        sc.close();
        PrimeCheck(num);
    }
}
