class Solution {
    public int[] findErrorNums(int[] nums) {

        int xor = 0;
        int[] result = new int[2];

        // Step 1: XOR all array elements
        for (int i = 0; i < nums.length; i++) {
            xor = xor ^ nums[i];
        }

        // Step 2: XOR numbers from 1 to n
        for (int i = 1; i <= nums.length; i++) {
            xor = xor ^ i;
        }

        // Step 3: Find rightmost set bit
        int rightmostSetBit = xor & -xor;

        int num1 = 0;
        int num2 = 0;

        // Step 4: Divide numbers into two groups
        for (int i = 0; i < nums.length; i++) {
            if ((nums[i] & rightmostSetBit) != 0) {
                num1 = num1 ^ nums[i];
            } else {
                num2 = num2 ^ nums[i];
            }
        }

        for (int i = 1; i <= nums.length; i++) {
            if ((i & rightmostSetBit) != 0) {
                num1 = num1 ^ i;
            } else {
                num2 = num2 ^ i;
            }
        }

        // Step 5: Identify duplicate and missing
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == num1) {
                result[0] = num1;
                result[1] = num2;
                return result;
            }
        }

        result[0] = num2;
        result[1] = num1;

        return result;
    }
}