public class Main {
    

    public static void main(String [] args)
    {
        int []arr = {1,1,1,1,5,2,2};
        int n= arr.length;

        int prefix [] = new int [n];

        prefix[0] = arr[0];

    
        for(int i =1 ; i < n ; i++)
        {
            prefix[i] = prefix[i-1] + arr[i];
        }
        for(int i =1 ; i < n ; i++)
        {
            System.out.println(prefix[i] + " ");
        }
        
        //suffix sum

        System.out.println("suffix sum :");

        int suffix [] = new int [n];

        suffix[n-1] = arr[n-1];

    
        for(int i =n-2 ; i >0 ; i--)
        {
            suffix[i] = suffix[i+1] + arr[i];
        }
        for(int i =1 ; i < n ; i++)
        {
            System.out.println(suffix[i] + " ");
        }

        // 3. Prefix Sum at Each Index
        // Find prefix sum up to index K
        // TC: O(n) for building prefix, O(1) for query
        // SC: O(n)

        int K1 = 3;

        int[] prefixk = new int[n];

        prefixk[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefixk[i] = prefixk[i - 1] + arr[i];
        }

        System.out.println("Prefix Sum up to index " + K1
                + " = " + prefixk[K1]);


        // 4. Suffix Sum at Each Index
        // Find suffix sum starting from index K
        // TC: O(n) for building suffix, O(1) for query
        // SC: O(n)

        int K2 = 2;

        int[] suffixk = new int[n];

        suffixk[n - 1] = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffixk[i] = suffixk[i + 1] + arr[i];
        }

        System.out.println("Suffix Sum from index " + K2
                + " = " + suffixk[K2]);


        // Print Prefix Array
        System.out.println("Prefix Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(prefix[i] + " ");
        }

        System.out.println();


        // Print Suffix Array
        System.out.println("Suffix Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(suffix[i] + " ");
        }


        

        // 5. Sum of First K Elements using Prefix Sum
        // TC: O(n), SC: O(n)

        int k1 = 3;

        int[] prefix1 = new int[n];

        prefix1[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix1[i] = prefix1[i - 1] + arr[i];
        }

        int sum1 = prefix1[k1 - 1];

        System.out.println("First K Elements Sum: " + sum1);


        // 6. Sum of Last K Elements using Suffix Sum
        // TC: O(n), SC: O(n)

        int k2 = 2;

        int[] suffix1 = new int[n];

        suffix1[n - 1] = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffix1[i] = suffix1[i + 1] + arr[i];
        }

        int sum2 = suffix1[n - k2];

        System.out.println("Last K Elements Sum: " + sum2);


        // 7. Range Sum Query using Prefix Sum
        // TC: O(n + q), SC: O(n)

        int[][] queries = {
            {0, 2},
            {1, 3},
            {2, 4}
        };

        for (int i = 0; i < queries.length; i++) {

            int L = queries[i][0];
            int R = queries[i][1];

            int sum;

            if (L == 0) {
                sum = prefix[R];
            } else {
                sum = prefix[R] - prefix[L - 1];
            }

            System.out.println("Range Sum (" + L + "," + R + "): " + sum);
        }


        // 8. Update Prefix Sum
        // TC: O(n), SC: O(n)

        int index = 2;
        int value = 15;

        arr[index] = value;

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        System.out.println("Updated Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        System.out.println("Updated Prefix Sum:");

        for (int i = 0; i < n; i++) {
            System.out.print(prefix[i] + " ");
        }
    }
}
