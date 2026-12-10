
import java.util.*;

public class Main5 {
    public static void main(String[] args) {

        // 9. SECOND LARGEST DISTINCT ELEMENT
        // TC: O(n), SC: O(1)

        int[] arr1 = {10, 20, 5, 30, 30, 40};

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr1.length; i++) {

            if (arr1[i] > largest) {
                secondLargest = largest;
                largest = arr1[i];
            }
            else if (arr1[i] > secondLargest && arr1[i] != largest) {
                secondLargest = arr1[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("9. Second Largest: Not Found");
        } else {
            System.out.println("9. Second Largest: " + secondLargest);
        }


        // 10. SECOND SMALLEST DISTINCT ELEMENT
        // TC: O(n), SC: O(1)

        int[] arr2 = {10, 20, 5, 30, 5, 40};

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int i = 0; i < arr2.length; i++) {

            if (arr2[i] < smallest) {
                secondSmallest = smallest;
                smallest = arr2[i];
            }
            else if (arr2[i] < secondSmallest && arr2[i] != smallest) {
                secondSmallest = arr2[i];
            }
        }

        if (secondSmallest == Integer.MAX_VALUE) {
            System.out.println("10. Second Smallest: Not Found");
        } else {
            System.out.println("10. Second Smallest: " + secondSmallest);
        }


        // 11. LEFT ROTATE ARRAY BY ONE
        // TC: O(n), SC: O(1)

        int[] arr3 = {1, 2, 3, 4, 5};

        int first = arr3[0];

        for (int i = 0; i < arr3.length - 1; i++) {
            arr3[i] = arr3[i + 1];
        }

        arr3[arr3.length - 1] = first;

        System.out.println("11. Left Rotate: " + Arrays.toString(arr3));


        // 12. RIGHT ROTATE ARRAY BY ONE
        // TC: O(n), SC: O(1)

        int[] arr4 = {1, 2, 3, 4, 5};

        int last = arr4[arr4.length - 1];

        for (int i = arr4.length - 1; i > 0; i--) {
            arr4[i] = arr4[i - 1];
        }

        arr4[0] = last;

        System.out.println("12. Right Rotate: " + Arrays.toString(arr4));


        // 13. LEFT ROTATE ARRAY BY K POSITIONS
        // Reversal algorithm
        // TC: O(n), SC: O(1)

        int[] arr5 = {1, 2, 3, 4, 5, 6, 7};

        int k = 3;
        int n = arr5.length;

        k = k % n;

        // Reverse first K elements
        int left = 0;
        int right = k - 1;

        while (left < right) {
            int temp = arr5[left];
            arr5[left] = arr5[right];
            arr5[right] = temp;
            left++;
            right--;
        }

        // Reverse remaining elements
        left = k;
        right = n - 1;

        while (left < right) {
            int temp = arr5[left];
            arr5[left] = arr5[right];
            arr5[right] = temp;
            left++;
            right--;
        }

        // Reverse entire array
        left = 0;
        right = n - 1;

        while (left < right) {
            int temp = arr5[left];
            arr5[left] = arr5[right];
            arr5[right] = temp;
            left++;
            right--;
        }

        System.out.println("13. Left Rotate by K: " + Arrays.toString(arr5));


        // 14. MOVE ZEROS TO END
        // TC: O(n), SC: O(1)

        int[] arr6 = {0, 1, 0, 3, 12};

        int index = 0;

        // Move all non-zero elements forward
        for (int i = 0; i < arr6.length; i++) {

            if (arr6[i] != 0) {
                arr6[index] = arr6[i];
                index++;
            }
        }

        // Fill remaining positions with zeros
        while (index < arr6.length) {
            arr6[index] = 0;
            index++;
        }

        System.out.println("14. Move Zeros: " + Arrays.toString(arr6));


        // 15. REMOVE DUPLICATES
        // HashSet approach
        // TC: O(n) average, SC: O(n)

        int[] arr7 = {1, 2, 2, 3, 4, 4, 5};

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int x : arr7) {
            set.add(x);
        }

        System.out.println("15. Unique Elements: " + set);


        // 16. FREQUENCY OF EACH ELEMENT
        // HashMap approach
        // TC: O(n) average, SC: O(n)

        int[] arr8 = {1, 2, 2, 3, 1, 4, 2, 3};

        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();

        for (int x : arr8) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        System.out.println("16. Frequency of Elements:");

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

    }
}
