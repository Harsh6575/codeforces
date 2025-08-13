/*
 * Problem: 136A - Presents
 * URL: https://codeforces.com/problemset/problem/136/A
 * 
 */

import java.util.Scanner;

public class CF136A_Presents {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] p = new int[n];
        for (int i = 0; i < n; i++) {
            p[arr[i] - 1] = i+1;
        }
        for (int i = 0; i < n; i++) {
            System.out.println(p[i]);
        }
        sc.close();
    }
}
