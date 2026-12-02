class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int leftSum = 0;
        int rightSum = 0;
        int result = 0;
        for(int i = 0; i<k; i++){
            leftSum = leftSum + cardPoints[i];
        }
            result = leftSum;

        for(int i = 0; i<k; i++){
            leftSum = leftSum - cardPoints[k-i-1];
            rightSum = rightSum + cardPoints[cardPoints.length-i-1];
            int temp = leftSum + rightSum;
            result = Math.max(result, temp);
        }


return result;
        
    }
}