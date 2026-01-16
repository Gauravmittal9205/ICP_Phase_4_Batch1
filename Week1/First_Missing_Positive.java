package Week1;

import java.util.*;

public class First_Missing_Positive {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(firstMissingPositive(arr));
        sc.close();
    }

    public static int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while ((nums[i] >= 1 && nums[i] <= n) && nums[nums[i] - 1] != nums[i]) { //
                // number must be in range (1 to n)
                // and it should be in its correct
                // position
                int ind = nums[i] - 1; // finding correct position of the number
                // Swaping the number
                int temp = nums[i];
                nums[i] = nums[ind];
                nums[ind] = temp;
            }
        }
        // Final Scan and search the missing number
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;

    }

}
// Brute Force Approach

// for (int i = 1; i <= n; i++) {
// int flag = 0;
// for (int j = 0; j < n; j++) {
// if (nums[j] == i) {
// flag = 1;
// break;
// }
// }
// if (flag == 0) {
// return i;
// }

// }
// return n + 1;
