
import java.util.*;

public class Main7 {
    public static void main(String[] args) {

        // 1. Print Array in Alternate Order
        int[] arr1 = {10, 20, 30, 40, 50, 60};

        System.out.print("1. Alternate Order: ");

        // First print even indices
        for (int i = 0; i < arr1.length; i += 2) {
            System.out.print(arr1[i] + " ");
        }

        // Then print odd indices
        for (int i = 1; i < arr1.length; i += 2) {
            System.out.print(arr1[i] + " ");
        }

        // TC: O(n), SC: O(1)


        // 2. Swap First and Last Elements
        int[] arr2 = {10, 20, 30, 40, 50};

        int temp = arr2[0];
        arr2[0] = arr2[arr2.length - 1];
        arr2[arr2.length - 1] = temp;

        System.out.println("\n\n2. After Swapping: " + Arrays.toString(arr2));

        // TC: O(1), SC: O(1)


        // 3. Count Positive, Negative and Zero Elements
        int[] arr3 = {10, -5, 0, 20, -8, 0, 15};

        int positive = 0, negative = 0, zero = 0;

        for (int i = 0; i < arr3.length; i++) {
            if (arr3[i] > 0) {
                positive++;
            } else if (arr3[i] < 0) {
                negative++;
            } else {
                zero++;
            }
        }

        System.out.println("\n3. Positive: " + positive);
        System.out.println("   Negative: " + negative);
        System.out.println("   Zero: " + zero);

        // TC: O(n), SC: O(1)


        // 4. Find All Indices of an Element
        int[] arr4 = {10, 20, 30, 20, 40, 20};
        int k = 20;

        System.out.print("\n4. Indices of " + k + ": ");

        boolean found = false;

        for (int i = 0; i < arr4.length; i++) {
            if (arr4[i] == k) {
                System.out.print(i + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.print("Element not found");
        }

        // TC: O(n), SC: O(1)


        // 5. Check Sorted Array
        int[] arr5 = {10, 20, 30, 40, 50};

        boolean sorted = true;

        for (int i = 0; i < arr5.length - 1; i++) {
            if (arr5[i] > arr5[i + 1]) {
                sorted = false;
                break;
            }
        }

        if (sorted) {
            System.out.println("\n\n5. Array is sorted");
        } else {
            System.out.println("\n\n5. Array is not sorted");
        }

        // TC: O(n), SC: O(1)


        // 6. Copy Array Elements
        int[] arr6 = {10, 20, 30, 40, 50};
        int[] copy = new int[arr6.length];

        for (int i = 0; i < arr6.length; i++) {
            copy[i] = arr6[i];
        }

        System.out.println("\n6. Original Array: " + Arrays.toString(arr6));
        System.out.println("   Copied Array: " + Arrays.toString(copy));

        // TC: O(n), SC: O(n)


        // 7. Replace Negative Elements with Zero
        int[] arr7 = {10, -20, 30, -40, 50, -60};

        for (int i = 0; i < arr7.length; i++) {
            if (arr7[i] < 0) {
                arr7[i] = 0;
            }
        }

        System.out.println("\n7. Updated Array: " + Arrays.toString(arr7));

        // TC: O(n), SC: O(1)


        // 8. Difference Between Maximum and Minimum
        int[] arr8 = {10, 5, 30, 2, 50, 15};

        int max = arr8[0];
        int min = arr8[0];

        for (int i = 1; i < arr8.length; i++) {
            if (arr8[i] > max) {
                max = arr8[i];
            }

            if (arr8[i] < min) {
                min = arr8[i];
            }
        }

        int difference = max - min;

        System.out.println("\n8. Maximum: " + max);
        System.out.println("   Minimum: " + min);
        System.out.println("   Difference: " + difference);

        // TC: O(n), SC: O(1)
    }
}
