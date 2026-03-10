//Link:https://leetcode.com/problems/fibonacci-number/description/

class FibonacciNumber {

    public int fib(int n) {
        if (n <= 1)
            return n;

        int[] fib = new int[n + 1];
        fib[0] = 0;
        fib[1] = 1;

        for (int i = 2; i <= n; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }

        return fib[n];
    }

    public static void main(String[] args) {
        int n = 5;
        FibonacciNumber dp = new FibonacciNumber();
        int ans = dp.fib(n);
        System.out.println(ans);
    }
}