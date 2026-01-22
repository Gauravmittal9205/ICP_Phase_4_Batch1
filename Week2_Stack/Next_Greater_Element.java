package Week2_Stack;

import java.util.*;

public class Next_Greater_Element {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int arr1[] = new int[n];
        int arr2[] = new int[m];
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }
        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }
        int res[] = nextGreaterElement(arr1, arr2);
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }
        sc.close();

    }

    // public static  int[] nextGreaterElement(int[] nums1, int[] nums2) {
    //     // pehle nums1 pr traverse kro 
    //     for(int i=0;i<nums1.length;i++){
    //         int ele=nums1[i];
    //         //flag set krlo it means abhi tak dusre array mai element mila nhi hai
    //         int flag=0;
    //         int j=0;
    //         // Now traverse on second array
    //         for(j=0;j<nums2.length;j++){
    //             // jese hi element second array mai mil jaye flag ko 1 set krdo
    //             if(ele==nums2[j]){
    //                 flag=1;
    //             }
    //             // ab agr flag 1 hai jese hi next graeter ele koi bhi mile ele se to use set krke break krjao
    //             if(nums2[j]>ele && flag==1){
    //                 nums1[i]=nums2[j];
    //                 break;
    //             }
    //         }
    //         // agr hum array ke last tk phunch gye aur next greater nhi mila to -1 rkh do
    //         if(j==nums2.length){
    //             nums1[i]=-1;
    //         }
    //     }
    //     return nums1;
    // }
    //Time Complexity: O(n*m)
    //Space Complexity: O(1)
    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = nums2.length - 1; i >= 0; i--) {
            while (!st.empty() && st.peek() <= nums2[i]) {
                st.pop();
            }
            if (st.empty()) {
                map.put(nums2[i], -1);
            } else {
                map.put(nums2[i], st.peek());
            }
            st.push(nums2[i]);
        }
        for (int i = 0; i < nums1.length; i++) {
            nums1[i] = map.get(nums1[i]);
        }
        return nums1;
    }
    //Time Complexity: O(n+m)
    //Space Complexity: O(m)

}
