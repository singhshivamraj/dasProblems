class Solution {
    public int findTheWinner(int n, int k) {
        return helperfun(n,k)+1;
        
    }
    public static int helperfun(int n , int k){
        if(n == 1){
            return 0;
        }
        int fnm1 = helperfun(n-1, k);
        int result = (fnm1 + k) % n;
        return result;
    }
}