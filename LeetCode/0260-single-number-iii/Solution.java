class Solution {
    public int[] singleNumber(int[] nums) {

        int result = 0;
        int[] ans = new int[2];

       
        for (int i = 0; i < nums.length; i++) {
            result = result ^ nums[i];
        }

        
        int mask = result & (-result);

        
        for (int i = 0; i < nums.length; i++) {

            if ((nums[i] & mask) == 0) {
                ans[0] = ans[0] ^ nums[i];
            } else {
                ans[1] = ans[1] ^ nums[i];
            }
        }

        return ans;
    }
}