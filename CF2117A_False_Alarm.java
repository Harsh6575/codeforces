/*
 * Problem: 2117A - False Alarm
 * URL: https://codeforces.com/problemset/problem/2117/A
 *
 */

import java.util.Scanner;

public class CF2117A_False_Alarm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int first = -1;
            int last = -1;
            for (int i = 0; i < n; i++){
                if(a[i] == 1) {
                    if (first == -1) {
                        first = i;
                    }
                    last = i;
                }
            }
            if(last-first+1<=x){
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
}
