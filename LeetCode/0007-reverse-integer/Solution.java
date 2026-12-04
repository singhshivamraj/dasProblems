class Solution {
    public static int reverse(int n) {
        int num = n;
        int last = 0;
        int largest = Integer.MAX_VALUE;
       while(n>0 || n<0){
        num = n%10;
        n = n/10;
        if(last > Integer.MAX_VALUE / 10 ||
   (last == Integer.MAX_VALUE / 10 && num > 7)) {
    return 0;
}
if(last < Integer.MIN_VALUE / 10) {
    return 0;
}
        last = last *10 + num;
        }
       return last;
       
    }
    public static void main(String[] args){
        int n = 34;
        System.out.println(reverse(n));
    }
}