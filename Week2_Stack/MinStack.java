package Week2_Stack;

import java.util.Stack;

public class MinStack {
    //Make pairs while pushing into the stack pair contain ele and min till the current element 
    class Pair {
        int ele;
        int min;

        public Pair(int ele, int min) {
            this.ele = ele;
            this.min = min;
        }
    }

    Stack<Pair> st;

    public MinStack() {
        st = new Stack<>();

    }

    public void push(int val) {
        // Agr stack khali hai to pehla ele hi min hoga so make pair and push it
        if (st.empty()) {
            st.push(new Pair(val, val));
            return;
        }
        //ele dalte wqt top pair se min nikalke update kro
        Pair p = new Pair(val, Math.min(val, st.peek().min));
        st.push(p);
    }

    public void pop() {
        st.pop();
    }

    public int top() {
        return st.peek().ele;
    }

    public int getMin() {
        return st.peek().min;
    }
}
