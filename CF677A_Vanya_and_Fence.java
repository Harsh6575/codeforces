/*
 * Problem: 677A - Vanya and Fence
 * URL: https://codeforces.com/problemset/problem/677/A
 * 
 */

import java.util.Scanner;

public class CF677A_Vanya_and_Fence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int h = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
        sc.close();
        int width=0;
        for (int i =0;i<n;i++){
            if(arr[i]>h){
                width+=2;
            }else {
                width++;
            }
        }
        System.out.println(width);
    }
}
