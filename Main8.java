
import java.util.*;

public class Main8 {
    public static void main(String[] args) {

        // 9. Left Rotate Array by K Positions
        int[] arr9 = {1, 2, 3, 4, 5};
        int k1 = 2;
        int n1 = arr9.length;

        k1 = k1 % n1;

        // Reverse first K elements
        int start = 0, end = k1 - 1;
        while (start < end) {
            int temp = arr9[start];
            arr9[start] = arr9[end];
            arr9[end] = temp;
            start++;
            end--;
        }

        // Reverse remaining elements
        start = k1;
        end = n1 - 1;
        while (start < end) {
            int temp = arr9[start];
            arr9[start] = arr9[end];
            arr9[end] = temp;
            start++;
            end--;
        }

        // Reverse entire array
        start = 0;
        end = n1 - 1;
        while (start < end) {
            int temp = arr9[start];
            arr9[start] = arr9[end];
            arr9[end] = temp;
            start++;
            end--;
        }

        System.out.println("9. Left Rotation: " + Arrays.toString(arr9));

        // TC: O(n), SC: O(1)


        // 10. Right Rotate Array by K Positions
        int[] arr10 = {1, 2, 3, 4, 5};
        int k2 = 2;
        int n2 = arr10.length;

        k2 = k2 % n2;

        // Reverse entire array
        start = 0;
        end = n2 - 1;
        while (start < end) {
            int temp = arr10[start];
            arr10[start] = arr10[end];
            arr10[end] = temp;
            start++;
            end--;
        }

        // Reverse first K elements
        start = 0;
        end = k2 - 1;
        while (start < end) {
            int temp = arr10[start];
            arr10[start] = arr10[end];
            arr10[end] = temp;
            start++;
            end--;
        }

        // Reverse remaining elements
        start = k2;
        end = n2 - 1;
        while (start < end) {
            int temp = arr10[start];
            arr10[start] = arr10[end];
            arr10[end] = temp;
            start++;
            end--;
        }

        System.out.println("10. Right Rotation: " + Arrays.toString(arr10));

        // TC: O(n), SC: O(1)


        // 11. Find Common Elements (including duplicates from first array)
        int[] arr11a = {1, 2, 2, 3, 4};
        int[] arr11b = {2, 2, 4, 5};

        HashSet<Integer> set11 = new HashSet<>();
        for (int x : arr11b) {
            set11.add(x);
        }

        System.out.print("11. Common Elements: ");
        for (int x : arr11a) {
            if (set11.contains(x)) {
                System.out.print(x + " ");
            }
        }
        System.out.println();

        // TC: O(n + m) average, SC: O(m)


        // 12. Find Union of Two Arrays (distinct elements)
        int[] arr12a = {1, 2, 3, 4};
        int[] arr12b = {3, 4, 5, 6};

        LinkedHashSet<Integer> union = new LinkedHashSet<>();

        for (int x : arr12a) {
            union.add(x);
        }

        for (int x : arr12b) {
            union.add(x);
        }

        System.out.println("12. Union: " + union);

        // TC: O(n + m) average, SC: O(n + m)


        // 13. Find Intersection of Two Arrays (distinct common elements)
        int[] arr13a = {1, 2, 2, 3, 4};
        int[] arr13b = {2, 2, 4, 5};

        HashSet<Integer> set13 = new HashSet<>();
        for (int x : arr13b) {
            set13.add(x);
        }

        LinkedHashSet<Integer> intersection = new LinkedHashSet<>();

        for (int x : arr13a) {
            if (set13.contains(x)) {
                intersection.add(x);
            }
        }

        System.out.println("13. Intersection: " + intersection);

        // TC: O(n + m) average, SC: O(n + m)


        // 14. Pair with Minimum Difference
        int[] arr14 = {8, 1, 5, 12, 3};

        Arrays.sort(arr14);

        int minDiff = Integer.MAX_VALUE;
        int first = 0, second = 0;

        for (int i = 0; i < arr14.length - 1; i++) {
            int diff = arr14[i + 1] - arr14[i];

            if (diff < minDiff) {
                minDiff = diff;
                first = arr14[i];
                second = arr14[i + 1];
            }
        }

        System.out.println("14. Minimum Difference Pair: " +
                           first + ", " + second);
        System.out.println("    Minimum Difference: " + minDiff);

        // TC: O(n log n), SC: O(1) auxiliary (sorting implementation may use extra space)


        // 15. Check Array Equality
        int[] arr15a = {10, 20, 30, 40};
        int[] arr15b = {10, 20, 30, 40};

        boolean equal = true;

        if (arr15a.length != arr15b.length) {
            equal = false;
        } else {
            for (int i = 0; i < arr15a.length; i++) {
                if (arr15a[i] != arr15b[i]) {
                    equal = false;
                    break;
                }
            }
        }

        if (equal) {
            System.out.println("15. Arrays are equal");
        } else {
            System.out.println("15. Arrays are not equal");
        }

        // TC: O(n), SC: O(1)


        // 16. Rearrange Positive and Negative Numbers Alternately
        int[] arr16 = {1, -2, 3, -4, -5, 6, 7, -8};

        ArrayList<Integer> positiveList = new ArrayList<>();
        ArrayList<Integer> negativeList = new ArrayList<>();

        for (int x : arr16) {
            if (x >= 0) {
                positiveList.add(x);
            } else {
                negativeList.add(x);
            }
        }

        int i = 0, p = 0, q = 0;

        // Start with positive, then negative
        while (p < positiveList.size() && q < negativeList.size()) {
            arr16[i++] = positiveList.get(p++);
            arr16[i++] = negativeList.get(q++);
        }

        // Add remaining positive elements
        while (p < positiveList.size()) {
            arr16[i++] = positiveList.get(p++);
        }

        // Add remaining negative elements
        while (q < negativeList.size()) {
            arr16[i++] = negativeList.get(q++);
        }

        System.out.println("16. Alternate Positive and Negative: " +
                           Arrays.toString(arr16));

        // TC: O(n), SC: O(n)
    }
}
