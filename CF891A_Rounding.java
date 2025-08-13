/*
 * Problem: 891A - Rounding
 * URL: https://codeforces.com/problemset/problem/891/A
 * 
 */

import java.util.Scanner;

public class CF891A_Rounding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        System.out.println(((n + 5) / 10) * 10);
    }
}
