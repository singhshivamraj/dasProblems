class Solution {
    public int reverse(int x) {
        int num = x;
        int last = 0;
        while (x != 0) {
            num = x % 10;
            x = x / 10;
            if (last > Integer.MAX_VALUE / 10 || (last == Integer.MAX_VALUE / 10 && num > 7)) {
                return 0;
            }

            if (last < Integer.MIN_VALUE / 10 ||
                    (last == Integer.MIN_VALUE / 10 && num < -8)) {
                return 0;
            }
            last = last * 10 + num;

        }

        return last;

    }
}