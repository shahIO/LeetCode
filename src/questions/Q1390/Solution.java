package questions.Q1390;

import java.util.*;

public class Solution {

    public int sumFourDivisors(int[] nums) {
        int max = 0;
        for (int x : nums) max = Math.max(max, x);
        int[] spf = buildSPF(max);

        long total = 0; // use long to be safe during accumulation

        for (int x : nums) {
            if (x < 6) continue; // small numbers can't have 4 divisors

            // Factorize x using SPF
            Map<Integer, Integer> factors = new HashMap<>();
            int n = x;
            while (n > 1) {
                int p = spf[n];
                int cnt = 0;
                while (n % p == 0) {
                    n /= p;
                    cnt++;
                }
                factors.put(p, factors.getOrDefault(p, 0) + cnt);
            }

            if (factors.size() == 1) {
                // candidate p^3
                Map.Entry<Integer, Integer> e = factors.entrySet().iterator().next();
                int p = e.getKey(), exp = e.getValue();
                if (exp == 3) {
                    total += 1L + p + (long)p * p + (long)p * p * p;
                }
            } else if (factors.size() == 2) {
                // candidate p^1 * q^1
                int[] exps = new int[2];
                int i = 0;
                long sum = 1;
                long prod = 1;
                for (Map.Entry<Integer, Integer> e : factors.entrySet()) {
                    if (e.getValue() != 1) { sum = -1; break; } // not exactly 1
                    int p = e.getKey();
                    sum += p;
                    prod *= p;
                    exps[i++] = e.getValue();
                }
                if (sum != -1) {
                    total += sum + prod; // 1 + p + q + p*q
                }
            }
            // else: has >2 prime factors or a square -> not 4 divisors
        }

        return (int) total;
    }

    // Smallest Prime Factor sieve
    private int[] buildSPF(int max) {
        int[] spf = new int[max + 1];
        if (max >= 1) spf[1] = 1;
        for (int i = 2; i <= max; i++) {
            if (spf[i] == 0) {
                spf[i] = i; // i is prime
                if ((long)i * i <= max) {
                    for (int j = i * i; j <= max; j += i) {
                        if (spf[j] == 0) spf[j] = i;
                    }
                }
            }
        }
        return spf;
    }

}
