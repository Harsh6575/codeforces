/*
 * Problem: Game of Mathletes
 * URL: https://codeforces.com/problemset/problem/2060/C
 *
 */

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class CF2060C_Game_of_Mathletes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            Map<Integer, Integer> freq = new HashMap<>();
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                freq.put(x, freq.getOrDefault(x, 0) + 1);
            }
            int score = 0;
            Set<Integer> visited = new HashSet<>();

            for (int x : freq.keySet()) {
                if (visited.contains(x))
                    continue;
                int complement = k - x;

                if (x == complement) {
                    score += freq.get(x) / 2;
                } else {
                    if (freq.containsKey(complement)) {
                        score += Math.min(freq.get(x), freq.get(complement));
                    }
                }
                visited.add(x);
                visited.add(complement);
            }

            System.out.println(score);
        }
        sc.close();
    }
}