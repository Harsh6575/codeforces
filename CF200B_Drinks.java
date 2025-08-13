/*
 * Problem: 200B - Drinks
 * URL: https://codeforces.com/problemset/problem/200/B
 *
 */

import java.util.Scanner;

public class CF200B_Drinks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t = n;
        int sum = 0;
        while (t-- >0){
            sum+=sc.nextInt();
        }
        double res = (double) sum / n;
        System.out.println(res);
        sc.close();
    }
}
