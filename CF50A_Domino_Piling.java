/*
 * Problem: 50A - Domino Piling
 * URL: https://codeforces.com/problemset/problem/50/A
 *
 */

import java.util.Scanner;

public class CF50A_Domino_Piling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        sc.close();
        System.out.println(((m*n)/2));
    }
}
