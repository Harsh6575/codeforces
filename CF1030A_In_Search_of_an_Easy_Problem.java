/*
 * Problem: 1030A - In Search of an Easy Problem
 * URL: https://codeforces.com/problemset/problem/1030/A
 *
 */

import java.util.Scanner;

public class CF1030A_In_Search_of_an_Easy_Problem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        for (int i = 0; i < n; i++) {
            if(arr[i]!=0){
                System.out.println("HARD");
                return;
            }
        }
        System.out.println("EASY");
    }
}
