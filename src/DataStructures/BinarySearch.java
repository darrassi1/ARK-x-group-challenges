package DataStructures;
import java.util.*;
public class BinarySearch {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Create and initialize the array
        int[] array = {2, 3, 6, 8, 4, 8, 7, 9};

        // Ask the user for a number to find
        System.out.print("Enter the number to find: ");
        int target = scan.nextInt();

        // Sort the array (Arrays.sort() modifies the original array)
        Arrays.sort(array);
        System.out.println("Sorted array: " + Arrays.toString(array));

        // Use Arrays.binarySearch() — built-in simple method!
        int index = Arrays.binarySearch(array, target);

        // Check if the element was found
        if (index >= 0) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found in the array.");
        }

        scan.close();
    }
}
