class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] result = new int[2];
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    result[k] = nums[j];
                    k++;
                }

            }
        }
        for (int i = 1; i <= nums.length; i++) {
            boolean found = false;

            for (int j = 0; j < nums.length; j++) {
                if (nums[j] == i) {
                    found = true;
                    break;
                }
            }

            if (found == false) {
                result[1] = i;
            }
        }

        return result;
    }
}