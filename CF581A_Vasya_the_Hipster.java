/*
 * Problem: 581A - Vasya the Hipster
 * URL: https://codeforces.com/problemset/problem/581/A
 * 
 */

import java.util.Scanner;

public class CF581A_Vasya_the_Hipster {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        sc.close();
        if (a > b) {
            int t = a;
            a = b;
            b=t;
        }
        System.out.print(a + " ");
        System.out.println((b-a)/2);
    }
}
