package Week1;

import java.util.*;

public class Index_Of_First_Ocuurence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String t = sc.nextLine();
        int n = str.length();
        int m = t.length();
        sc.close();
        for (int i = 0; i <= n - m; i++) {
            if (str.substring(i, i + m).equals(t)) {
                System.out.println(i);
                return;
            }
        }
        System.out.println(-1);

    }
}