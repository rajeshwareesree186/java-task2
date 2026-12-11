
import java.util.Arrays;

public class Main1 {
    public static void main(String[] args) {

        // 9. EQUILIBRIUM INDEX
        // TC: O(n), SC: O(1)

        int[] arr1 = {1, 3, 5, 2, 2};

        int total = 0;
        for (int x : arr1) {
            total += x;
        }

        int left = 0;
        int equilibrium = -1;

        for (int i = 0; i < arr1.length; i++) {

            int right = total - left - arr1[i];

            if (left == right) {
                equilibrium = i;
                break;
            }

            left += arr1[i];
        }

        System.out.println("9. Equilibrium Index: " + equilibrium);


        // 10. PIVOT INDEX
        // TC: O(n), SC: O(1)

        int[] arr2 = {1, 7, 3, 6, 5, 6};

        total = 0;
        for (int x : arr2) {
            total += x;
        }

        left = 0;
        int pivot = -1;

        for (int i = 0; i < arr2.length; i++) {

            int right = total - left - arr2[i];

            if (left == right) {
                pivot = i;
                break;
            }

            left += arr2[i];
        }

        System.out.println("10. Pivot Index: " + pivot);


        // 11. PRODUCT OF ARRAY EXCEPT SELF
        // TC: O(n), SC: O(n) extra space
        // Output array is not counted as extra space.

        int[] arr3 = {1, 2, 3, 4};

        int n = arr3.length;
        int[] product = new int[n];

        Arrays.fill(product, 1);

        int prefix = 1;

        for (int i = 0; i < n; i++) {
            product[i] = prefix;
            prefix *= arr3[i];
        }

        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {
            product[i] *= suffix;
            suffix *= arr3[i];
        }

        System.out.println("11. Product Except Self: "
                + Arrays.toString(product));


        // 12. LEFT SUM AND RIGHT SUM
        // TC: O(n), SC: O(n) for storing output

        int[] arr4 = {2, 4, 6, 8, 10};

        n = arr4.length;
        total = 0;

        for (int x : arr4) {
            total += x;
        }

        left = 0;

        int[] leftSum = new int[n];
        int[] rightSum = new int[n];

        for (int i = 0; i < n; i++) {

            leftSum[i] = left;

            rightSum[i] = total - left - arr4[i];

            left += arr4[i];
        }

        System.out.println("12. Left Sums: "
                + Arrays.toString(leftSum));

        System.out.println("12. Right Sums: "
                + Arrays.toString(rightSum));


        // 13. MAXIMUM PREFIX SUM
        // TC: O(n), SC: O(1)

        int[] arr5 = {-2, 3, -1, 5, -4};

        int prefixSum = 0;
        int maxPrefix = Integer.MIN_VALUE;

        for (int x : arr5) {

            prefixSum += x;

            maxPrefix = Math.max(maxPrefix, prefixSum);
        }

        System.out.println("13. Maximum Prefix Sum: "
                + maxPrefix);


        // 14. MAXIMUM SUFFIX SUM
        // TC: O(n), SC: O(1)

        int[] arr6 = {-2, 3, -1, 5, -4};

        int suffixSum = 0;
        int maxSuffix = Integer.MIN_VALUE;

        for (int i = arr6.length - 1; i >= 0; i--) {

            suffixSum += arr6[i];

            maxSuffix = Math.max(maxSuffix, suffixSum);
        }

        System.out.println("14. Maximum Suffix Sum: "
                + maxSuffix);


        // 15. MINIMUM DIFFERENCE BETWEEN LEFT AND RIGHT SUM
        // TC: O(n), SC: O(1)

        int[] arr7 = {1, 2, 3, 4, 5};

        total = 0;

        for (int x : arr7) {
            total += x;
        }

        left = 0;
        int minDiff = Integer.MAX_VALUE;
        int minDiffIndex = -1;

        for (int i = 0; i < arr7.length; i++) {

            int right = total - left - arr7[i];

            int diff = Math.abs(left - right);

            if (diff < minDiff) {
                minDiff = diff;
                minDiffIndex = i;
            }

            left += arr7[i];
        }

        System.out.println("15. Minimum Difference Index: "
                + minDiffIndex);

        System.out.println("Minimum Difference: " + minDiff);


        // 16. SPLIT ARRAY INTO TWO EQUAL SUM PARTS
        // TC: O(n), SC: O(1)

        int[] arr8 = {1, 2, 3, 3};

        total = 0;

        for (int x : arr8) {
            total += x;
        }

        left = 0;
        boolean canSplit = false;
        int splitIndex = -1;

        for (int i = 0; i < arr8.length - 1; i++) {

            left += arr8[i];

            int right = total - left;

            if (left == right) {
                canSplit = true;
                splitIndex = i;
                break;
            }
        }

        System.out.println("16. Can Split: " + canSplit);

        if (canSplit) {
            System.out.println("Split After Index: " + splitIndex);
        }
    }
}
