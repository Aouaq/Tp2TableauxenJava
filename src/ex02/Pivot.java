package ex02;

import java.util.Arrays;

public class Pivot {
    public static void main(String[] args) {
        int[] t = {2, 4, 3, 5, 6 };

        int n = t.length;
        int[] left= new int[n];
        int[] right= new int[n];

        for (int i = 0; i < t.length; i++) {


            left[0] = 0;
            for (int j = 1; j < n; j++) {
                left[j] = Math.max(left[j - 1], t[j - 1]);
            }

            right[n - 1] = Integer.MAX_VALUE;
            for (int j = n - 2; j >= 0; j--) {
                right[j] = Math.min(right[j + 1], t[j + 1]);
            }

        }
        for (int j = 1; j < n-1; j++) {
            if (left[j] <= t[j] && t[j] <= right[j]) {
                System.out.println(t[j] + " is a pivot");
            }
        }
    }
}
