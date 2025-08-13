/*
 * Problem: 996A - Hit the Lottery
 * URL: https://codeforces.com/problemset/problem/996/A
 * 
 */

import java.util.Scanner;

public class CF996A_Hit_the_Lottery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        int[] coins = {100, 20, 10, 5, 1};
        int count = 0;
        for (int coin : coins) {
            count += n / coin;
            n %= coin;
        }
        System.out.println(count);
    }
}
