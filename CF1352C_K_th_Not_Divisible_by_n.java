/*
 * Problem: 1352C - K-th Not Divisible by n
 * URL: https://codeforces.com/problemset/problem/1352/C
 */

import java.util.Scanner;

public class CF1352C_K_th_Not_Divisible_by_n {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();

        while (t-- >0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            System.out.println(k + (k - 1) / (n - 1));
        }
        sc.close();
    }
}
