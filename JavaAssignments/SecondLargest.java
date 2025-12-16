// Program to find the second largest number from an array.
public class SecondLargest {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 72, 39, 44, 39, 74 };
        int firstLargest = -999, secondLargest = -999;

        for (int i : arr) {
            if (firstLargest < i) {
                secondLargest = firstLargest;
                firstLargest = i;
            } else if (secondLargest < i) {
                secondLargest = i;
            }
        }

        System.out.println("Largest element of an array is: " + firstLargest);
        System.out.println("Second largest element of an array is: " + secondLargest);
    }
}
