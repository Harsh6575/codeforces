/*
 * Problem: 1335A - Candies and Two Sisters
 * URL: https://codeforces.com/problemset/problem/1335/A
 * 
 */

import java.util.Scanner;

public class CF1335A_Candies_and_Two_Sisters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        while (t-- >0){
            System.out.println((sc.nextInt()-1)/2);
        }
        sc.close();
    }
}
