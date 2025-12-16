// Program to reverse the elements of an array.
public class ReverseArray {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 83, 22, 4, 1 };
        int frontPointer = 0, lastPointer = arr.length - 1;

        System.out.println("\nOriginal array: ");
        for (int i : arr) {
            System.out.print(i + " ");
        }

        for (int a = 0; a < (arr.length / 2); a++) {
            int temp = arr[frontPointer];
            arr[frontPointer] = arr[lastPointer];
            arr[lastPointer] = temp;
            frontPointer++;
            lastPointer--;
        }

        System.out.println("\nReversed array is: ");
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
