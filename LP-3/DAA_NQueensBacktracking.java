import java.util.Arrays;
import java.util.Scanner;

public class DAA_NQueensBacktracking {

    private int N;
    private int[][] board;
    private int solutionCount = 0;

    public NQueensBacktracking(int n) {
        this.N = n;
        this.board = new int[n][n];
    }

    private void printSolution() {
        solutionCount++;
        System.out.println("\nSolution " + solutionCount + ":");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(" " + board[i][j] + " ");
            }
            System.out.println();
        }
    }

    private boolean isSafe(int row, int col) {
        int i, j;

        for (i = 0; i < col; i++) {
            if (board[row][i] == 1) {
                return false;
            }
        }

        for (i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        for (i = row, j = col; j >= 0 && i < N; i++, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        return true;
    }

    private boolean solveNQUtil(int col) {

        if (col >= N) {
            printSolution();
            return true;
        }

        boolean isPrePlaced = false;
        for (int row = 0; row < N; row++) {
            if (board[row][col] == 1) {
                isPrePlaced = true;
                break;
            }
        }

        if (isPrePlaced) {
            return solveNQUtil(col + 1);
        }

        boolean foundSolution = false;

        for (int i = 0; i < N; i++) {
            if (isSafe(i, col)) {
                board[i][col] = 1;

                if (solveNQUtil(col + 1)) {
                    foundSolution = true;
                }

                board[i][col] = 0;
            }
        }

        return foundSolution;
    }

    public void solveNQueens(int initialRow, int initialCol) {

        for (int[] row : board) {
            Arrays.fill(row, 0);
        }

        if (initialRow >= 0 && initialRow < N && initialCol >= 0 && initialCol < N) {
            board[initialRow][initialCol] = 1;
        } else {
            System.out.println("Invalid initial position for the first Queen.");
            return;
        }

        solveNQUtil(0);

        if (solutionCount == 0) {
            System.out.println("Solution does not exist for N=" + N + " with the first queen placed at (" + initialRow
                    + ", " + initialCol + ")");
        } else {
            System.out.println("\nTotal solutions found: " + solutionCount);
        }

        System.out.println("Time Complexity (Worst Case): O(N!) [cite: 457]");
        System.out.println("Space Complexity: O(N^2) for the board array + O(N) for recursion stack.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the board size N (e.g., 4, 8): ");
        int n = scanner.nextInt();

        System.out.print("Enter the row for the pre-placed Queen (0 to N-1, e.g., 1 for 4x4): ");
        int initialRow = scanner.nextInt();

        System.out.print("Enter the column for the pre-placed Queen (0 to N-1, e.g., 0 for 4x4): ");
        int initialCol = scanner.nextInt();
        scanner.close();

        NQueensBacktracking queenSolver = new NQueensBacktracking(n);
        queenSolver.solveNQueens(initialRow, initialCol);
    }
}