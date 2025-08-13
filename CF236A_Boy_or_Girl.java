/*
 * Problem: 236A - Boy or Girl
 * URL: https://codeforces.com/problemset/problem/236/A
 *
 */

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CF236A_Boy_or_Girl {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine();
        sc.close();
        Set<Character> set = new HashSet<>();
        for (int i = 0; i < word.length(); i++) {
            set.add(word.charAt(i));
        }
        if(set.size()%2==0){
            System.out.println("CHAT WITH HER!");
        }else {
            System.out.println("IGNORE HIM!");
        }
    }
}
