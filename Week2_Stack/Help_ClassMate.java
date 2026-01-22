package Week2_Stack;

import java.util.*;

public class Help_ClassMate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        } 
        arr=help_classmate(arr, n);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }

    public static int[] help_classmate(int arr[], int n) {
        Stack<Integer> st=new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!st.empty() && st.peek()>=arr[i]){
                st.pop();
            }
            int temp=arr[i];
            if(st.empty()){
                arr[i]=-1;
            }
            else{
                arr[i]=st.peek();
            }
            st.push(temp);
        }
        
        return arr;
    }
    
}
