class Solution {
    public int pivotIndex(int[] nums) {
        int leftsum =0; 
        int rightsum = 0;
        int result = 0;
        for(int i =0; i<nums.length; i++){
            rightsum =0;
            for(int j = i+1; j<nums.length; j++){
                rightsum += nums[j];
            }

            if(leftsum == rightsum){
                result = i;
                return result;
            }

            leftsum += nums[i];

            
        }





        return -1;
    }


}