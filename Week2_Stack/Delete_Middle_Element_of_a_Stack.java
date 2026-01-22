package Week2_Stack;

import java.util.*;

public class Delete_Middle_Element_of_a_Stack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            s.push(a);
        }
        deleteMid(s);
        sc.close();
    }

    public static void deleteMid(Stack<Integer> s) {
        // code here
        Stack<Integer> st = new Stack<>();
        int size = s.size();
        // stack ke size ke half ele ek dusri stack mai daldo
        int n = size / 2;
        for (int i = 0; i <= n; i++) {
            st.push(s.pop());
        }
        // new stack pr top pr ab middle ele hoga so remove it
        st.pop();
        //wapas bache hue ele ko original stack mai daldo
        while (!st.empty()) {
            s.push(st.pop());
        }
    }
}

// Using Recursion (Optimize)
// public void deleteMid(Stack<Integer> s) {
// // code here
// int size=s.size();
// deletemid(s,0,size/2);
// }
// public static void deletemid(Stack<Integer> s,int i,int mid){
// if(i==mid){
// s.pop();
// return;
// }
// int ele=s.pop();
// deletemid(s,i+1,mid);
// s.push(ele);
// }
