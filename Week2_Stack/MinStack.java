package Week2_Stack;

import java.util.Stack;

public class MinStack {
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
        if (st.empty()) {
            st.push(new Pair(val, val));
            return;
        }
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
