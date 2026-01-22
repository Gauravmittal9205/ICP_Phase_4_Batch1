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
            // agar character C hai to remove previous ele
            if (arr[i].equals("C")) {
                st.pop();
            } 
            // agar character D hai to double the previous ele and push it again in stack
            else if (arr[i].equals("D")) {
                int num = Integer.parseInt(st.peek());
                st.push(String.valueOf(2 * num));
            }
            // agar character + hai to previous two ele ko add krdo then unke result ko push krdo stack mai
            else if (arr[i].equals("+")) {
                int num1 = Integer.parseInt(st.pop());
                int num2 = Integer.parseInt(st.pop());
                st.push(String.valueOf(num2));
                st.push(String.valueOf(num1));
                st.push(String.valueOf(num1 + num2));
            } 
            // Iske alawa character digit hi hoga push it in stack
            else {
                st.push(arr[i]);
            }
        }

        // At last stack mai jo bhi hai uska total krke treturn krdo
        int ans = 0;
        while (!st.empty()) {
            ans += Integer.parseInt(st.pop());
        }
        return ans;
    }
}
