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
            //Agr opening bracket hai to push krdo stack mai
            if (s.charAt(i) == '(' || s.charAt(i) == '[' || s.charAt(i) == '{') {
                st.push(s.charAt(i));
            } 
            // Agr closing hai to check kro ki stack khali to nhi and ye bhi chek kro ki bracket match kiye ya nhi
            else {
                if (st.empty() || (s.charAt(i) == ')' && (st.peek() == '[' || st.peek() == '{'))) {
                    return false;
                } else if (st.empty() || (s.charAt(i) == ']' && (st.peek() == '(' || st.peek() == '{'))) {
                    return false;
                } else if (st.empty() || (s.charAt(i) == '}' && (st.peek() == '(' || st.peek() == '['))) {
                    return false;
                }
                //Bracket agr match nhi hua hoga to upr ki conditions false return kr dengi agr ho gya hoga to yahan se pop krdo 
                st.pop();
            }
            i++;
        }
        // Agr match krte krte stack khali ho gyi to return true otherwise false
        if (st.empty()) {
            return true;
        }
        return false;
    }

}
