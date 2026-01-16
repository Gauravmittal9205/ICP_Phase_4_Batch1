package Week1;

import java.util.*;

public class Sieve_of_Eratosthenes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(countPrimes(n));
        sc.close();
    }

    public static int countPrimes(int n) {
        if (n <= 1) {
            return 0;
        }
        int arr[] = new int[n];
        Arrays.fill(arr, 0);
        arr[0] = 1;
        arr[1] = 1;
        for (int i = 2; i * i < n; i++) {
            if (arr[i] == 0) {
                for (int j = i * i; j < n; j += i) {
                    if (j % i == 0) {
                        arr[j] = 1;
                    }
                }
            }
        }
        int c = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                c++;
            }
        }
        return c;
    }

}
