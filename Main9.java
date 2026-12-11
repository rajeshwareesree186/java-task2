
import java.util.*;

public class Main9 {
    public static void main(String[] args) {

        // 17. Longest Consecutive Sequence
        int[] arr17 = {100, 4, 200, 1, 3, 2};

        HashSet<Integer> set17 = new HashSet<>();

        for (int x : arr17) {
            set17.add(x);
        }

        int longest = 0;

        for (int x : set17) {

            // Start counting only if x is the beginning
            // of a consecutive sequence
            if (!set17.contains(x - 1)) {
                int current = x;
                int count = 1;

                while (set17.contains(current + 1)) {
                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        System.out.println("17. Longest Consecutive Sequence: " + longest);

        // TC: O(n) average, SC: O(n)


        // 18. Subarray with Given Sum (Non-negative Array)
        int[] arr18 = {1, 2, 3, 7, 5};
        int k18 = 12;

        int left = 0;
        int sum = 0;
        boolean found18 = false;

        for (int right = 0; right < arr18.length; right++) {
            sum += arr18[right];

            // Shrink window while sum is greater than target
            while (sum > k18 && left <= right) {
                sum -= arr18[left];
                left++;
            }

            if (sum == k18) {
                System.out.println("18. Subarray Found from index "
                        + left + " to " + right);
                found18 = true;
                break;
            }
        }

        if (!found18) {
            System.out.println("18. No subarray found");
        }

        // TC: O(n), SC: O(1)


        // 19. Maximum Product Subarray
        int[] arr19 = {2, 3, -2, 4};

        int maxProduct = arr19[0];
        int minProduct = arr19[0];
        int result19 = arr19[0];

        for (int i = 1; i < arr19.length; i++) {
            int x = arr19[i];

            // Negative value swaps maximum and minimum roles
            if (x < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            maxProduct = Math.max(x, maxProduct * x);
            minProduct = Math.min(x, minProduct * x);

            result19 = Math.max(result19, maxProduct);
        }

        System.out.println("19. Maximum Product Subarray: " + result19);

        // TC: O(n), SC: O(1)


        // 20. Trapping Rain Water (Two Pointer Approach)
        int[] arr20 = {4, 2, 0, 3, 2, 5};

        int l = 0;
        int r = arr20.length - 1;

        int leftMax = 0;
        int rightMax = 0;
        int water = 0;

        while (l < r) {

            if (arr20[l] < arr20[r]) {

                if (arr20[l] >= leftMax) {
                    leftMax = arr20[l];
                } else {
                    water += leftMax - arr20[l];
                }

                l++;

            } else {

                if (arr20[r] >= rightMax) {
                    rightMax = arr20[r];
                } else {
                    water += rightMax - arr20[r];
                }

                r--;
            }
        }

        System.out.println("20. Trapped Rain Water: " + water);

        // TC: O(n), SC: O(1)


        // 21. Best Time to Buy and Sell Stock
        int[] prices = {7, 1, 5, 3, 6, 4};

        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {

            // Calculate profit if selling today
            int profit = prices[i] - minPrice;

            maxProfit = Math.max(maxProfit, profit);

            // Update minimum buying price
            minPrice = Math.min(minPrice, prices[i]);
        }

        System.out.println("21. Maximum Stock Profit: " + maxProfit);

        // TC: O(n), SC: O(1)


        // 22. First Repeating Element
        // Smallest first occurrence index
        int[] arr22 = {10, 5, 3, 4, 3, 5, 6};

        HashMap<Integer, Integer> frequency22 = new HashMap<>();

        for (int x : arr22) {
            frequency22.put(x, frequency22.getOrDefault(x, 0) + 1);
        }

        int firstRepeating = -1;

        for (int x : arr22) {
            if (frequency22.get(x) > 1) {
                firstRepeating = x;
                break;
            }
        }

        System.out.println("22. First Repeating Element: " + firstRepeating);

        // TC: O(n) average, SC: O(n)


        // 23. First Non-Repeating Element
        int[] arr23 = {4, 5, 1, 2, 1, 4, 5};

        HashMap<Integer, Integer> frequency23 = new HashMap<>();

        for (int x : arr23) {
            frequency23.put(x, frequency23.getOrDefault(x, 0) + 1);
        }

        int firstNonRepeating = -1;

        for (int x : arr23) {
            if (frequency23.get(x) == 1) {
                firstNonRepeating = x;
                break;
            }
        }

        System.out.println("23. First Non-Repeating Element: "
                + firstNonRepeating);

        // TC: O(n) average, SC: O(n)


        // 24. Next Greater Element
        int[] arr24 = {4, 5, 2, 10, 8};

        int[] nge = new int[arr24.length];

        Stack<Integer> stack = new Stack<>();

        for (int i = arr24.length - 1; i >= 0; i--) {

            // Remove elements smaller than or equal to current
            while (!stack.isEmpty() && stack.peek() <= arr24[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                nge[i] = -1;
            } else {
                nge[i] = stack.peek();
            }

            stack.push(arr24[i]);
        }

        System.out.println("24. Next Greater Elements: "
                + Arrays.toString(nge));

        // TC: O(n), SC: O(n)


        // 25. Rearrange Array by Index
        // Each value tells the index where it should be placed.
        int[] arr25 = {2, 0, 1, 4, 3};

        int[] rearranged = new int[arr25.length];

        for (int i = 0; i < arr25.length; i++) {
            rearranged[arr25[i]] = i;
        }

        System.out.println("25. Rearranged Array: "
                + Arrays.toString(rearranged));

        // TC: O(n), SC: O(n)
    }
}
