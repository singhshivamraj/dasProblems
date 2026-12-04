class Solution {
    public int firstMissingPositive(int[] nums) {

        // HashSet<Integer> set = new Hashset<>();
          HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i<nums.length; i++){
            if(nums[i] > 0){
                set.add(nums[i]);
            }
        }

        int num =1;
        for(int i =0; i<nums.length; i++){
            if(set.contains(num) == true){
                num++;
            }
        }

        return num;
    }
}