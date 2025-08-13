/*
 * Problem: 4A - Watermelon
 * URL: https://codeforces.com/problemset/problem/4/A
 *
 */

import java.util.Scanner;

public class CF4A_Watermelon {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt();
        sc.close();
        if(w>2 && w%2==0){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}
