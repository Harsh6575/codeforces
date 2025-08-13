/*
 * Problem: 520A - Pangram
 * URL: https://codeforces.com/problemset/problem/520/A
 * 
 */

import java.util.Scanner;

public class CF520A_Pangram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        String input = sc.nextLine().toLowerCase();
        sc.close();
        
        if (input.length() < 26) {
            System.out.println("NO");
            return;
        }

        boolean[] seen = new boolean[26];
        for (char ch : input.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                seen[ch - 'a'] = true;
            }
        }

        for (boolean b : seen) {
            if (!b) {
                System.out.println("NO");
                return;
            }
        }

        System.out.println("YES");
    }
}
