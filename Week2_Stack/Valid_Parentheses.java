package Week2_Stack;

import java.util.*;

public class Valid_Parentheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(isValid(s));
        sc.close();
    }

    public static boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == '(' || s.charAt(i) == '[' || s.charAt(i) == '{') {
                st.push(s.charAt(i));
            } else {
                if (st.empty() || (s.charAt(i) == ')' && (st.peek() == '[' || st.peek() == '{'))) {
                    return false;
                } else if (st.empty() || (s.charAt(i) == ']' && (st.peek() == '(' || st.peek() == '{'))) {
                    return false;
                } else if (st.empty() || (s.charAt(i) == '}' && (st.peek() == '(' || st.peek() == '['))) {
                    return false;
                }

                st.pop();
            }
            i++;
        }
        if (st.empty()) {
            return true;
        }
        return false;
    }

}
