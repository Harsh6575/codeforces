/*
 * Problem: 281A - Word Capitalization
 * URL: https://codeforces.com/problemset/problem/281/A
 *
 */

import java.util.Scanner;

public class CF281A_Word_Capitalization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        sc.close();
        System.out.println(s.substring(0, 1).toUpperCase() + s.substring(1));
    }
}
