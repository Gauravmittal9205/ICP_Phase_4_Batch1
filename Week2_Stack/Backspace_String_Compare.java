package Week2_Stack;

import java.util.Scanner;
import java.util.Stack;

public class Backspace_String_Compare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String t = sc.nextLine();
        System.out.println(backspaceCompare(s, t));
        sc.close();
        
    }

    public static boolean backspaceCompare(String s, String t) {
        Stack<Character> st1 = new Stack<>();
        Stack<Character> st2 = new Stack<>();
        String str1 = backspace(s, st1);
        String str2 = backspace(t, st2);
        if (str1.equals(str2)) {
            return true;
        }
        return false;
    }

    public static String backspace(String s, Stack<Character> st) {
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '#') {
                if (!st.empty()) {
                    st.pop();
                } else {
                    continue;
                }
            } else {
                st.push(s.charAt(i));
            }
        }
        String str = "";
        while (!st.empty()) {
            str = st.pop() + str;
        }
        return str;
    }
}
