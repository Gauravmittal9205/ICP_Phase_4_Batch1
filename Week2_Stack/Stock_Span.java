package Week2_Stack;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Stock_Span {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        ArrayList<Integer> a = calculateSpan(arr);
        System.out.print(a);
        sc.close();
    }

    public static ArrayList<Integer> calculateSpan(int[] arr) {
        // code here
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            while (!st.empty() && arr[st.peek()] <= arr[i]) {
                st.pop();
            }
            if (st.empty()) {
                ans.add(i + 1);
            } else {
                ans.add(i - st.peek());
            }
            st.push(i);
        }
        return ans;
    }

}
