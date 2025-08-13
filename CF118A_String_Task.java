/*
 * Problem: 118A - String Task
 * URL: https://codeforces.com/problemset/problem/118/A
 *
 */

import java.util.Scanner;

public class CF118A_String_Task {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = Character.toLowerCase(s.charAt(i));
            if ("aeiouy".indexOf(ch) != -1) {
                continue; // skip vowels
            }
            sb.append('.');
            sb.append(ch);
        }
        System.out.println(sb.toString());
        sc.close();
    }
}