class Solution {
    public double myPow(double x, int n) {

        long power = n;

        if (power < 0) {
            power = -power;
        }

        if (power == 0) {
            return 1.0;
        }

        double half = myPow(x, (int) (power / 2));

        double result;

        if (power % 2 == 0) {
            result = half * half;
        } else {
            result = half * half * x;
        }

        if (n < 0) {
            return 1.0 / result;
        }

        return result;
    }
}