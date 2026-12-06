class Solution {

    public int findNumbers(int[] nums) {
        return solve(nums, 0);
    }

    public int solve(int[] nums, int i) {

        if (i == nums.length) {
            return 0;
        }

        int digits = countDigits(nums[i]);

        int count = 0;

        if (digits % 2 == 0) {
            count = 1;
        }

        return count + solve(nums, i + 1);
    }

    public int countDigits(int num) {

        if (num == 0) {
            return 0;
        }

        return 1 + countDigits(num / 10);
    }
}