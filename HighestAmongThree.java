import java.util.Scanner;

public class HighestAmongThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int fn, sn, tn;
        System.out.print("\nEnter three numbers: ");
        fn = sc.nextInt();
        sn = sc.nextInt();
        tn = sc.nextInt();
        sc.close();

        if (fn > sn && fn > tn) {
            System.out.println(fn + " is the largest number.");
        } else if (sn > fn && sn > tn) {
            System.out.println(sn + " is the largest number.");
        } else {
            System.out.println(tn + " is the largest number.");
        }
    }
}
