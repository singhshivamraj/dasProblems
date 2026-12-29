class Solution {
    public int countPrimes(int n) {

        boolean[] res = new boolean[n];
        int count = 0;

        for (int i = 2; i < n; i++) {
            res[i] = true;
        }

        for (int i = 2; i < n; i++) {

            if (res[i] == true) {

                count++;

                for (int j = i * 2; j < n; j += i) {
                    res[j] = false;
                }
            }
        }

        return count;
    }
}