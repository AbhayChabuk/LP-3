import java.util.Scanner;

public class DAA_Fibonacci {
    public static long fibonacciRecursive(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    public static long fibonacciNonRecursive(int n) {
        if (n <= 1) {
            return n;
        }

        long fnm2 = 0;
        long fnm1 = 1;
        long fn = 0;

        for (int i = 2; i <= n; i++) {
            fn = fnm1 + fnm2;
            fnm2 = fnm1;
            fnm1 = fn;
        }
        return fn;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number n to find the nth Fibonacci number: ");
        int n = scanner.nextInt();
        scanner.close();

        if (n < 0) {
            System.out.println("Fibonacci number is not defined for negative input.");
            return;
        }

        long resultNonRec = fibonacciNonRecursive(n);
        System.out.println("\nNon-Recursive Fibonacci of " + n + " is: " + resultNonRec);
        System.out.println("Time Complexity (Non-Recursive): O(n)");
        System.out.println("Space Complexity (Non-Recursive): O(1)");
        long resultRec = fibonacciRecursive(n);
        System.out.println("\nRecursive Fibonacci of " + n + " is: " + resultRec);
        System.out.println("Time Complexity (Recursive): O(2^n)");
        System.out.println("Space Complexity (Recursive): O(n)");
    }
}
