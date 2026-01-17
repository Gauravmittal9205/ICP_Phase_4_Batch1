package Week1.Challenges;

import java.util.Scanner;

public class Hotels_Along_the_Croatian_Coast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int m = sc.nextInt();
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        // Optimize Approach (Sliding Window)
        int max = Integer.MIN_VALUE;
        int i = 0;
        int j = 0;
        int sum = 0;
        while (i < n && j < n) {
            sum += arr[j];
            while (sum > m) {
                sum -= arr[i];
                i++;
            }
            max = Math.max(max, sum);
            j++;
        }
        System.out.println(max);
        sc.close();
    }

}

// Brute Force Approach
// int max = Integer.MIN_VALUE;
// for (int i = 0; i < n; i++) {
// int sum = 0;
// for (int j = i; j < n; j++) {
// if ((sum + arr[j]) <= m) {
// sum += arr[j];
// } else {
// break;
// }
// }
// max = Math.max(max, sum);
// }
// System.out.println(max);