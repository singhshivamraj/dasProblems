class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int sum = 0;
        int result = 0;
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];

        }

        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {
                sum = 0;
                if ((j - i + 1) % 2 != 0) {
                    if (i == 0) {
                        sum = prefix[j];
                    } else {
                        sum = prefix[j] - prefix[i - 1];
                    }
                }
                result +=sum;
            }

        }

        return result;
    }
}