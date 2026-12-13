import java.util.Scanner;

public class Recursion {
    public static void main(String[] args) {
        int ans = fibo(10);
        System.out.println(ans);
    }
    // Fibonacci Numbers with Recursion
    static int fibo(int n) {
        // base condition
        if (n < 2) {
            return n;
        }
        return fibo(n - 1) + fibo(n - 2);
    }
}