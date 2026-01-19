package Week2_Stack;

import java.util.*;

public class Reverse_a_String_using_Stack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(reverse(s));
        sc.close();
    }

    public static String reverse(String S) {
        // code here
        String s = "";
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < S.length(); i++) {
            st.push(S.charAt(i));
        }
        while (!st.empty()) {
            s = s + st.pop();
        }
        return s;
    }
}
