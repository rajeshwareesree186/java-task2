
import java.util.*;

public class Main3 {
    public static void main(String[] args) {

        // 17. SUBARRAY SUM EQUALS K
        // Count continuous subarrays whose sum equals K.
        // TC: O(n), SC: O(n)

        int[] arr1 = {1, 2, 3, -2, 2};
        int k1 = 3;

        HashMap<Integer, Integer> map1 = new HashMap<>();

        map1.put(0, 1);

        int prefix1 = 0;
        int count1 = 0;

        for (int x : arr1) {

            prefix1 += x;

            count1 += map1.getOrDefault(prefix1 - k1, 0);

            map1.put(prefix1,
                    map1.getOrDefault(prefix1, 0) + 1);
        }

        System.out.println("17. Subarray Sum Equals K: " + count1);


        // 18. ZERO SUM SUBARRAY
        // Check whether any continuous subarray has sum zero.
        // TC: O(n), SC: O(n)

        int[] arr2 = {4, 2, -3, 1, 6};

        HashSet<Integer> set2 = new HashSet<>();

        set2.add(0);

        int prefix2 = 0;
        boolean zeroFound = false;

        for (int x : arr2) {

            prefix2 += x;

            if (set2.contains(prefix2)) {
                zeroFound = true;
                break;
            }

            set2.add(prefix2);
        }

        System.out.println("18. Zero Sum Subarray: " + zeroFound);


        // 19. LONGEST SUBARRAY WITH SUM K
        // Find the maximum length of a subarray with sum K.
        // TC: O(n), SC: O(n)

        int[] arr3 = {10, 5, 2, 7, 1, 9};
        int k3 = 15;

        HashMap<Integer, Integer> map3 = new HashMap<>();

        map3.put(0, -1);

        int prefix3 = 0;
        int maxLength3 = 0;

        for (int i = 0; i < arr3.length; i++) {

            prefix3 += arr3[i];

            if (map3.containsKey(prefix3 - k3)) {

                int length = i - map3.get(prefix3 - k3);

                maxLength3 = Math.max(maxLength3, length);
            }

            // Store only the first occurrence.
            map3.putIfAbsent(prefix3, i);
        }

        System.out.println("19. Longest Subarray Sum K: " + maxLength3);


        // 20. COUNT ZERO SUM SUBARRAYS
        // Count all continuous subarrays having sum zero.
        // TC: O(n), SC: O(n)

        int[] arr4 = {1, -1, 2, -2, 3};

        HashMap<Integer, Integer> map4 = new HashMap<>();

        map4.put(0, 1);

        int prefix4 = 0;
        int count4 = 0;

        for (int x : arr4) {

            prefix4 += x;

            count4 += map4.getOrDefault(prefix4, 0);

            map4.put(prefix4,
                    map4.getOrDefault(prefix4, 0) + 1);
        }

        System.out.println("20. Count Zero Sum Subarrays: " + count4);


        // 21. EQUAL NUMBER OF ZEROS AND ONES
        // Find the longest subarray with equal zeros and ones.
        // Replace 0 with -1.
        // TC: O(n), SC: O(n)

        int[] arr5 = {0, 1, 0, 1, 1, 0, 0};

        HashMap<Integer, Integer> map5 = new HashMap<>();

        map5.put(0, -1);

        int prefix5 = 0;
        int maxLength5 = 0;

        for (int i = 0; i < arr5.length; i++) {

            if (arr5[i] == 0) {
                prefix5 -= 1;
            } else {
                prefix5 += 1;
            }

            if (map5.containsKey(prefix5)) {

                int length = i - map5.get(prefix5);

                maxLength5 = Math.max(maxLength5, length);

            } else {
                map5.put(prefix5, i);
            }
        }

        System.out.println("21. Equal Zeros and Ones: " + maxLength5);


        // 22. COUNT SUBARRAYS WITH EQUAL SUM (TARGET K)
        // Same problem as Question 17.
        // TC: O(n), SC: O(n)

        int[] arr6 = {1, 2, 3, -2, 2};
        int k6 = 3;

        HashMap<Integer, Integer> map6 = new HashMap<>();

        map6.put(0, 1);

        int prefix6 = 0;
        int count6 = 0;

        for (int x : arr6) {

            prefix6 += x;

            count6 += map6.getOrDefault(prefix6 - k6, 0);

            map6.put(prefix6,
                    map6.getOrDefault(prefix6, 0) + 1);
        }

        System.out.println("22. Count Subarrays with Target K: " + count6);


        // 23. SUBARRAY SUM DIVISIBLE BY K
        // Count subarrays whose sum is divisible by K.
        // TC: O(n), SC: O(n)

        int[] arr7 = {4, 5, 0, -2, -3, 1};
        int k7 = 5;

        HashMap<Integer, Integer> map7 = new HashMap<>();

        map7.put(0, 1);

        int prefix7 = 0;
        int count7 = 0;

        for (int x : arr7) {

            prefix7 += x;

            int remainder = ((prefix7 % k7) + k7) % k7;

            count7 += map7.getOrDefault(remainder, 0);

            map7.put(remainder,
                    map7.getOrDefault(remainder, 0) + 1);
        }

        System.out.println("23. Subarrays Divisible by K: " + count7);


        // 24. LONGEST SUBARRAY WITH EQUAL ZEROS AND ONES
        // Same problem as Question 21.
        // TC: O(n), SC: O(n)

        int[] arr8 = {0, 0, 1, 0, 1, 1, 0};

        HashMap<Integer, Integer> map8 = new HashMap<>();

        map8.put(0, -1);

        int prefix8 = 0;
        int maxLength8 = 0;

        for (int i = 0; i < arr8.length; i++) {

            prefix8 += (arr8[i] == 0) ? -1 : 1;

            if (map8.containsKey(prefix8)) {

                maxLength8 = Math.max(
                        maxLength8,
                        i - map8.get(prefix8)
                );

            } else {
                map8.put(prefix8, i);
            }
        }

        System.out.println("24. Longest Equal Zeros and Ones: " + maxLength8);


        // 25. COUNT SUBARRAYS WITH GIVEN XOR
        // Count continuous subarrays whose XOR equals K.
        // TC: O(n), SC: O(n)

        int[] arr9 = {4, 2, 2, 6, 4};
        int k9 = 6;

        HashMap<Integer, Integer> map9 = new HashMap<>();

        map9.put(0, 1);

        int xor = 0;
        int count9 = 0;

        for (int x : arr9) {

            xor = xor ^ x;

            int required = xor ^ k9;

            count9 += map9.getOrDefault(required, 0);

            map9.put(xor,
                    map9.getOrDefault(xor, 0) + 1);
        }

        System.out.println("25. Count Subarrays with Given XOR: " + count9);

    }
}
