package ex01;

import java.util.Arrays;

public class SousSuiteMaximal {

    public static int Min(int[] t) {
        int min = t[0];
        for (int i = 1; i < t.length; i++) {
            if (t[i] < min) {
                min = t[i];
            }
        }
        return min;
    }

    public static int[] Chaine(int[] t) {
        int n = t.length;
        int[] dp = new int[n];
        int[] prev = new int[n];

        Arrays.fill(dp, 1);
        Arrays.fill(prev, -1);

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (t[j] < t[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
        }

        int maxIndex = 0;
        for (int i = 1; i < n; i++) {
            if (dp[i] > dp[maxIndex]) {
                maxIndex = i;
            }
        }

        int length = dp[maxIndex];
        int[] chaine = new int[length];
        int currentIndex = maxIndex;

        for (int i = length - 1; i >= 0; i--) {
            chaine[i] = t[currentIndex];
            currentIndex = prev[currentIndex];
        }

        return chaine;
    }

    public static void main(String[] args) {
        int[] t = {2, 1, 4, 2, 3, 5, 1, 7};
        System.out.println("Min value: " + Min(t));
        System.out.println("Longest Increasing Subsequence: " + Arrays.toString(Chaine(t)));
        System.out.println("Longest Increasing Subsequence: " + Chaine(t).length);
    }
}
