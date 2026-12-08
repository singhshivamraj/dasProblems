class Solution {
        long MOD = 1000000007;

    public int countGoodNumbers(long n) {
        long evenCount = (n + 1) / 2;
        long oddCount = n / 2;

        long even = power(5, evenCount);
        long odd = power(4, oddCount);

        return (int) ((even * odd) % MOD);
    }


public long power(long x, long n) {
    if (n == 0) {
        return 1;
    }

    long half = power(x, n / 2);
    long result = (half * half) % MOD;

    if (n % 2 != 0) {
        result = (result * x) % MOD;
    }

    return result;
}

}
