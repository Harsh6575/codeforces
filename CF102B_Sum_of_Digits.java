/*
 * Problem: 102B - Sum of Digits
 * URL: https://codeforces.com/problemset/problem/102/B
 *
 */

import java.util.Scanner;

public class CF102B_Sum_of_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(sc.next());
        int steps = 0;
        sc.close();
        
        if (sb.length() == 1) {
            System.out.println(0);
            return;
        }
        
        while (sb.length() >1){
            int sum = 0;
            for (int i = 0; i < sb.length(); i++) {
                sum += sb.charAt(i) - '0';
            }
            sb = new StringBuilder(String.valueOf(sum));
            steps++;
        }
        System.out.println(steps);
    }
}
