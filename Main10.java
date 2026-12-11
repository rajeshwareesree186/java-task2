
import java.util.*;

public class Main10 {

    // 1. Replace Each Element with Its Rank
    // TC: O(n log n)
    // SC: O(n)

    static int[] replaceWithRank(int[] arr) {

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        HashMap<Integer, Integer> map = new HashMap<>();

        int rank = 1;

        for (int x : sorted) {
            if (!map.containsKey(x)) {
                map.put(x, rank++);
            }
        }

        int[] result = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            result[i] = map.get(arr[i]);
        }

        return result;
    }


    // 2. Find Smallest Missing Positive Number
    // TC: O(n)
    // SC: O(1)

    static int smallestMissingPositive(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            while (arr[i] > 0 &&
                   arr[i] <= n &&
                   arr[arr[i] - 1] != arr[i]) {

                int temp = arr[i];
                arr[i] = arr[temp - 1];
                arr[temp - 1] = temp;
            }
        }

        for (int i = 0; i < n; i++) {

            if (arr[i] != i + 1) {
                return i + 1;
            }
        }

        return n + 1;
    }


    // 3. Rearrange Array in Wave Form
    // TC: O(n)
    // SC: O(1)

    static void waveForm(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            if (i % 2 == 0) {

                if (arr[i] < arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }

            } else {

                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
    }


    // 4. Maximum Element in Every Window
    // TC: O(n)
    // SC: O(k)

    static int[] maxInWindow(int[] arr, int k) {

        if (k <= 0 || k > arr.length) {
            return new int[0];
        }

        int n = arr.length;
        int[] result = new int[n - k + 1];

        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            // Remove indices outside the window
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Remove smaller elements
            while (!dq.isEmpty() &&
                   arr[dq.peekLast()] <= arr[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            // Store maximum after first window
            if (i >= k - 1) {
                result[i - k + 1] = arr[dq.peekFirst()];
            }
        }

        return result;
    }


    // 5. Minimum Distance Between Two Elements
    // TC: O(n)
    // SC: O(1)

    static int minDistance(int[] arr, int x, int y) {

        int lastX = -1;
        int lastY = -1;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == x) {
                lastX = i;

                if (lastY != -1) {
                    min = Math.min(min, Math.abs(lastX - lastY));
                }
            }

            if (arr[i] == y) {
                lastY = i;

                if (lastX != -1) {
                    min = Math.min(min, Math.abs(lastX - lastY));
                }
            }
        }

        // When both values are the same,
        // find distance between consecutive occurrences.
        if (x == y) {

            lastX = -1;
            min = Integer.MAX_VALUE;

            for (int i = 0; i < arr.length; i++) {

                if (arr[i] == x) {

                    if (lastX != -1) {
                        min = Math.min(min, i - lastX);
                    }

                    lastX = i;
                }
            }
        }

        return min == Integer.MAX_VALUE ? -1 : min;
    }


    // 6. Maximum Circular Subarray Sum
    // TC: O(n)
    // SC: O(1)

    static int maxCircularSum(int[] arr) {

        int total = 0;

        int maxSum = arr[0];
        int minSum = arr[0];

        int currentMax = 0;
        int currentMin = 0;

        for (int x : arr) {

            currentMax = Math.max(x, currentMax + x);
            maxSum = Math.max(maxSum, currentMax);

            currentMin = Math.min(x, currentMin + x);
            minSum = Math.min(minSum, currentMin);

            total += x;
        }

        // All elements are negative
        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, total - minSum);
    }


    // 7. Rearrange Array in Maximum-Minimum Order
    // TC: O(n)
    // SC: O(n)

    static int[] maxMinOrder(int[] arr) {

        int n = arr.length;

        int[] result = new int[n];

        int left = 0;
        int right = n - 1;

        int index = 0;

        while (left <= right) {

            result[index++] = arr[right--];

            if (left <= right) {
                result[index++] = arr[left++];
            }
        }

        return result;
    }


    // 8. Find Maximum Occurring Element
    // TC: O(n log n)
    // SC: O(n)

    static int maxOccurring(int[] arr) {

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int x : arr) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        int answer = arr[0];
        int maxFrequency = 0;

        for (int x : map.keySet()) {

            if (map.get(x) > maxFrequency) {

                maxFrequency = map.get(x);
                answer = x;
            }
        }

        return answer;
    }


    public static void main(String[] args) {

        // 1. Replace Each Element with Its Rank
        int[] arr1 = {40, 10, 20, 30};
        System.out.println("1. Rank: " +
                Arrays.toString(replaceWithRank(arr1)));


        // 2. Smallest Missing Positive
        int[] arr2 = {3, 4, -1, 1};
        System.out.println("2. Smallest Missing Positive: " +
                smallestMissingPositive(arr2));


        // 3. Wave Form
        int[] arr3 = {1, 2, 3, 4, 5};
        waveForm(arr3);
        System.out.println("3. Wave Form: " +
                Arrays.toString(arr3));


        // 4. Maximum in Every Window
        int[] arr4 = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        System.out.println("4. Window Maximum: " +
                Arrays.toString(maxInWindow(arr4, k)));


        // 5. Minimum Distance
        int[] arr5 = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};
        System.out.println("5. Minimum Distance: " +
                minDistance(arr5, 5, 6));


        // 6. Maximum Circular Subarray Sum
        int[] arr6 = {5, -3, 5};
        System.out.println("6. Circular Maximum Sum: " +
                maxCircularSum(arr6));


        // 7. Maximum-Minimum Order
        int[] arr7 = {1, 2, 3, 4, 5, 6};
        System.out.println("7. Maximum-Minimum Order: " +
                Arrays.toString(maxMinOrder(arr7)));


        // 8. Maximum Occurring Element
        int[] arr8 = {4, 2, 4, 3, 2, 4, 2};
        System.out.println("8. Maximum Occurring Element: " +
                maxOccurring(arr8));
    }
}
