package Week2_Stack;

import java.util.Scanner;
import java.util.Stack;

public class BaseBall_Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String arr[] = new String[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }
        System.out.println(calPoints(arr));
        sc.close();
    }

    public static int calPoints(String[] arr) {
        Stack<String> st = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals("C")) {
                st.pop();
            } else if (arr[i].equals("D")) {
                int num = Integer.parseInt(st.peek());
                st.push(String.valueOf(2 * num));
            } else if (arr[i].equals("+")) {
                int num1 = Integer.parseInt(st.pop());
                int num2 = Integer.parseInt(st.pop());
                st.push(String.valueOf(num2));
                st.push(String.valueOf(num1));
                st.push(String.valueOf(num1 + num2));
            } else {
                st.push(arr[i]);
            }
        }
        int ans = 0;
        while (!st.empty()) {
            ans += Integer.parseInt(st.pop());
        }
        return ans;
    }
}
