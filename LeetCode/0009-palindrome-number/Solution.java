class Solution {
    public boolean isPalindrome(int x) {

        int num = 0;
        int temp = x;
        int last = 0;
        while (x > 0){
            num = x % 10;
            x = x /10;
            last = last * 10 + num;
        }
        boolean result = false;
        if(last == temp){
            result = true;
        }

        return result;

        
    }
}