
import java.util.*;

public class Main6 {
    public static void main(String[] args) {

        // 17. FIND MISSING NUMBER
        // Numbers from 1 to N, one number missing.
        // TC: O(n), SC: O(1)

        int[] arr1 = {1, 2, 4, 5, 6};
        int n1 = 6;

        int total1 = n1 * (n1 + 1) / 2;
        int sum1 = 0;

        for (int x : arr1) {
            sum1 += x;
        }

        int missing = total1 - sum1;

        System.out.println("17. Missing Number: " + missing);


        // 18. FIND DUPLICATE ELEMENTS
        // TC: O(n) average, SC: O(n)

        int[] arr2 = {1, 2, 3, 2, 4, 5, 1, 3};

        HashSet<Integer> seen = new HashSet<>();
        LinkedHashSet<Integer> duplicates = new LinkedHashSet<>();

        for (int x : arr2) {

            if (seen.contains(x)) {
                duplicates.add(x);
            } else {
                seen.add(x);
            }
        }

        System.out.println("18. Duplicate Elements: " + duplicates);


        // 19. LEADERS IN AN ARRAY
        // An element is greater than all elements to its right.
        // TC: O(n), SC: O(n) for storing leaders

        int[] arr3 = {16, 17, 4, 3, 5, 2};

        ArrayList<Integer> leaders = new ArrayList<>();

        int maxRight = Integer.MIN_VALUE;

        for (int i = arr3.length - 1; i >= 0; i--) {

            if (arr3[i] > maxRight) {
                leaders.add(arr3[i]);
                maxRight = arr3[i];
            }
        }

        Collections.reverse(leaders);

        System.out.println("19. Leaders: " + leaders);


        // 20. MAJORITY ELEMENT
        // Boyer-Moore Voting Algorithm.
        // TC: O(n), SC: O(1)

        int[] arr4 = {2, 2, 1, 1, 2, 2, 2};

        int candidate = 0;
        int count = 0;

        for (int x : arr4) {

            if (count == 0) {
                candidate = x;
            }

            if (x == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // Verify candidate because majority may not exist.
        count = 0;

        for (int x : arr4) {
            if (x == candidate) {
                count++;
            }
        }

        if (count > arr4.length / 2) {
            System.out.println("20. Majority Element: " + candidate);
        } else {
            System.out.println("20. Majority Element: Not Found");
        }


        // 21. MAXIMUM DIFFERENCE
        // Find maximum arr[j] - arr[i], where j > i.
        // TC: O(n), SC: O(1)

        int[] arr5 = {2, 3, 10, 6, 4, 8, 1};

        int minSoFar = arr5[0];
        int maxDiff = Integer.MIN_VALUE;

        for (int i = 1; i < arr5.length; i++) {

            int diff = arr5[i] - minSoFar;

            maxDiff = Math.max(maxDiff, diff);

            minSoFar = Math.min(minSoFar, arr5[i]);
        }

        System.out.println("21. Maximum Difference: " + maxDiff);


        // 22. MAXIMUM SUBARRAY SUM
        // Kadane's Algorithm.
        // TC: O(n), SC: O(1)

        int[] arr6 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int currentSum = arr6[0];
        int maxSum = arr6[0];

        for (int i = 1; i < arr6.length; i++) {

            currentSum = Math.max(arr6[i],
                    currentSum + arr6[i]);

            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("22. Maximum Subarray Sum: " + maxSum);


        // 23. TWO SUM PROBLEM
        // Find two indices whose elements add up to K.
        // TC: O(n) average, SC: O(n)

        int[] arr7 = {2, 7, 11, 15};
        int k = 9;

        HashMap<Integer, Integer> map = new HashMap<>();

        boolean found = false;

        for (int i = 0; i < arr7.length; i++) {

            int required = k - arr7[i];

            if (map.containsKey(required)) {

                System.out.println("23. Two Sum Indices: "
                        + map.get(required) + ", " + i);

                System.out.println("   Elements: "
                        + required + ", " + arr7[i]);

                found = true;
                break;
            }

            map.put(arr7[i], i);
        }

        if (!found) {
            System.out.println("23. Two Sum: Not Found");
        }


        // 24. SORT ARRAY OF 0s, 1s AND 2s
        // Dutch National Flag Algorithm.
        // TC: O(n), SC: O(1)

        int[] arr8 = {2, 0, 2, 1, 1, 0};

        int low = 0;
        int mid = 0;
        int high = arr8.length - 1;

        while (mid <= high) {

            if (arr8[mid] == 0) {

                int temp = arr8[low];
                arr8[low] = arr8[mid];
                arr8[mid] = temp;

                low++;
                mid++;

            } else if (arr8[mid] == 1) {

                mid++;

            } else {

                int temp = arr8[mid];
                arr8[mid] = arr8[high];
                arr8[high] = temp;

                high--;
            }
        }

        System.out.println("24. Sorted 0s, 1s, 2s: "
                + Arrays.toString(arr8));


        // 25. MERGE TWO SORTED ARRAYS
        // Two Pointer Approach.
        // TC: O(n + m), SC: O(n + m)

        int[] arr9 = {1, 3, 5, 7};
        int[] arr10 = {2, 4, 6, 8};

        int n = arr9.length;
        int m = arr10.length;

        int[] merged = new int[n + m];

        int i = 0;
        int j = 0;
        int index = 0;

        while (i < n && j < m) {

            if (arr9[i] <= arr10[j]) {
                merged[index] = arr9[i];
                i++;
            } else {
                merged[index] = arr10[j];
                j++;
            }

            index++;
        }

        // Copy remaining elements from first array
        while (i < n) {
            merged[index] = arr9[i];
            i++;
            index++;
        }

        // Copy remaining elements from second array
        while (j < m) {
            merged[index] = arr10[j];
            j++;
            index++;
        }

        System.out.println("25. Merged Array: "
                + Arrays.toString(merged));

    }
}
