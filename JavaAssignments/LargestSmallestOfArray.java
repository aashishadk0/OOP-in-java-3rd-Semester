// Program to find the largest and smallest element of an array.
public class LargestSmallestOfArray {
    public static void main(String[] args) {
        int arr[] = { 1, 22, 53, 52, 4, 22, 43, 94, 34 };
        int smallest, largest;
        smallest = largest = arr[0];
        for (int i : arr) {
            if (smallest > i) {
                smallest = i;
            }
            if (largest < i) {
                largest = i;
            }
        }
        System.out
                .println("Smallest element of array is " + smallest + " and largest element of an array is " + largest);
    }
}
