package Week1;

import java.util.*;

public class Median_Of_Two_Sorted_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int arr1[] = new int[n];
        int arr2[] = new int[m];
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }
        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }
        // Brute Force Approach
        int ans[] = new int[m + n];
        for (int i = 0; i < n; i++) {
            ans[i] = arr1[i];
        }
        for (int i = 0; i < m; i++) {
            ans[i + n] = arr2[i];
        }
        // Sort the Array
        Arrays.sort(ans);
        // For Odd Length
        if ((m + n) % 2 != 0) {
            System.out.println(ans[(m + n) / 2]);
        }
        // For Even Length
        else {
            System.out.println((ans[(m + n) / 2] + ans[(m + n) / 2 + 1]) / 2);
        }
    }

}
