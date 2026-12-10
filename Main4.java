
import java.util.Arrays;

public class Main4 {
    public static void main(String[] args) {

        // 1. ARRAY TRAVERSAL
        // TC: O(n), SC: O(1)

        int[] arr1 = {10, 20, 30, 40, 50};

        System.out.print("1. Array Elements: ");

        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

        System.out.println();


        // 2. SUM OF ARRAY ELEMENTS
        // TC: O(n), SC: O(1)

        int[] arr2 = {10, 20, 30, 40, 50};

        int sum = 0;

        for (int i = 0; i < arr2.length; i++) {
            sum += arr2[i];
        }

        System.out.println("2. Sum: " + sum);


        // 3. AVERAGE OF ARRAY ELEMENTS
        // TC: O(n), SC: O(1)

        int[] arr3 = {10, 20, 30, 40, 50};

        int total = 0;

        for (int i = 0; i < arr3.length; i++) {
            total += arr3[i];
        }

        double average = (double) total / arr3.length;

        System.out.println("3. Average: " + average);


        // 4. MAXIMUM ELEMENT
        // TC: O(n), SC: O(1)

        int[] arr4 = {12, 45, 7, 89, 23};

        int max = arr4[0];

        for (int i = 1; i < arr4.length; i++) {

            if (arr4[i] > max) {
                max = arr4[i];
            }
        }

        System.out.println("4. Maximum Element: " + max);


        // 5. MINIMUM ELEMENT
        // TC: O(n), SC: O(1)

        int[] arr5 = {12, 45, 7, 89, 23};

        int min = arr5[0];

        for (int i = 1; i < arr5.length; i++) {

            if (arr5[i] < min) {
                min = arr5[i];
            }
        }

        System.out.println("5. Minimum Element: " + min);


        // 6. COUNT EVEN AND ODD ELEMENTS
        // TC: O(n), SC: O(1)

        int[] arr6 = {10, 15, 20, 25, 30, 35};

        int even = 0;
        int odd = 0;

        for (int i = 0; i < arr6.length; i++) {

            if (arr6[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("6. Even Count: " + even);
        System.out.println("   Odd Count: " + odd);


        // 7. SEARCH AN ELEMENT
        // TC: O(n), SC: O(1)

        int[] arr7 = {10, 20, 30, 40, 50};

        int k = 30;
        boolean found = false;

        for (int i = 0; i < arr7.length; i++) {

            if (arr7[i] == k) {
                found = true;
                break;
            }
        }

        System.out.println("7. Element Found: " + found);


        // 8. REVERSE AN ARRAY IN-PLACE
        // TC: O(n), SC: O(1)

        int[] arr8 = {10, 20, 30, 40, 50};

        int left = 0;
        int right = arr8.length - 1;

        while (left < right) {

            int temp = arr8[left];

            arr8[left] = arr8[right];

            arr8[right] = temp;

            left++;
            right--;
        }

        System.out.println("8. Reversed Array: "
                + Arrays.toString(arr8));

    }
}
