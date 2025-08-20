/*
 * Problem: 2131A - Lever
 * URL: https://codeforces.com/problemset/problem/2131/A
 *
 */

import java.util.Scanner;

public class CF2131A_Lever {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }
            int surplus = 0;
            for (int i = 0; i < n; i++) {
                int diff = a[i] - b[i];
                if (diff > 0) surplus += diff;
            }
            System.out.println(surplus + 1);
        }
        sc.close();
    }
}