/*
 * Problem: 2126A - Only One Digit
 * URL: https://codeforces.com/problemset/problem/2126/A
 * 
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class CF2126A_Only_One_Digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- >0){
            int x = sc.nextInt();
            List<Integer> list = new ArrayList<>();
            while (x!=0){
                list.addLast(x%10);
                x=x/10;
            }
            Collections.sort(list);
            System.out.println(list.getFirst());
        }
        sc.close();
    }
}
