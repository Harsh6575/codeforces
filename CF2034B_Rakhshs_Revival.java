/*
 * Problem: Rakhsh's Revival
 * URL: https://codeforces.com/problemset/problem/2034/B
 *
 */

import java.util.Scanner;

public class CF2034B_Rakhshs_Revival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();
            int ans = 0;
            int zeros = 0;

            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '0') {
                    zeros++;
                } else {
                    zeros = 0;
                }

                if (zeros == m) {
                    ans++;
                    zeros = 0;
                    i += k - 1;
                }
            }
            
            System.out.println(ans);
        }
        sc.close();
    }
}