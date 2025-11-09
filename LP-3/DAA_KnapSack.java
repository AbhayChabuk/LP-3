import java.util.Arrays;
import java.util.Scanner;

public class DAA_KnapSack {
    public static int knapSack(int W, int[] wt, int[] val, int n) {
        int[][] K = new int[n + 1][W + 1];

        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (i == 0 || w == 0) {

                    K[i][w] = 0;
                } else if (wt[i - 1] <= w) {

                    K[i][w] = Math.max(val[i - 1] + K[i - 1][w - wt[i - 1]], K[i - 1][w]);
                } else {
                    K[i][w] = K[i - 1][w]; // [cite: 349]
                }
            }
        }
        return K[n][W];
    }

    public static void main(String[] args) {
        int[] val = { 60, 100, 120 };
        int[] wt = { 10, 20, 30 };
        int W = 50;
        int n = val.length;

        int maxValue = knapSack(W, wt, val, n);
        System.out.println("Maximum value for 0/1 Knapsack (DP) is: " + maxValue);

        System.out.println("\nTime Complexity: O(n*W) where n is number of items and W is the capacity. [cite: 356]");
        System.out.println("Space Complexity: O(n*W) for the DP table.");
    }
}