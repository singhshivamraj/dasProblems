class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[nums.length * 2];
        int c = 0;
        for (int i = 0; i < nums.length; i++) {
            ans[c] = nums[i];
            c++;
        }
        for (int i = 0; i < nums.length; i++) {
        ans[c] = nums[i];
        c++;
        }
        return ans;
    }
}