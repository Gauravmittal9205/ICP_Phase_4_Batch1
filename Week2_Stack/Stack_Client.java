package Week2_Stack;

public class Stack_Client {
    public static void main(String[] args) {
        Stack_ st = new Stack_(6);
        st.push(2);
        st.push(4);
        st.push(8);
        st.push(5);
        st.push(1);
        st.push(9);
        // st.display();
        st.pop();
        st.display();
        System.out.println(st.isEmpty());

    }

}
