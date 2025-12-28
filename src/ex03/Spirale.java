package ex03;

import java.util.Arrays;
import java.util.Scanner;

public class Spirale {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[][] mat = new int[n][n];

        int value = 1;
        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;

        while (top <= bottom && left <= right) {

            for (int j = left; j <= right; j++) {
                mat[top][j] = value++;
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                mat[i][right] = value++;
            }
            right--;

            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    mat[bottom][j] = value++;
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    mat[i][left] = value++;
                }
                left++;
            }
        }

        for (int[] row : mat) {
            System.out.println(Arrays.toString(row));
        }
    }
}
