package Week1;

import java.util.*;

public class _3Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        Set<List<Integer>> li = new HashSet<>();
        for (int i = 0; i < n - 2; i++) {
            int j = i + 1;
            int k = n - 1;
            // int sum = 0;
            while (j < k) {
                if ((arr[i] + arr[j] + arr[k]) == 0) {
                    List<Integer> a = new ArrayList<>();
                    a.add(arr[i]);
                    a.add(arr[j]);
                    a.add(arr[k]);
                    j++;
                    k--;
                    li.add(a);
                } else if ((arr[i] + arr[j] + arr[k]) > 0) {
                    k--;
                } else {
                    j++;
                }
            }

        }
        System.out.println(new ArrayList<>(li));
        sc.close();
    }

}
