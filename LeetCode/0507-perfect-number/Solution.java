class Solution {
    public boolean checkPerfectNumber(int num) {
        int temp = 0;
        int divValue = 0;
        boolean result = false;
        for (int i = 0; i <= num; i++) {
            temp = temp + 1;
            if (num % temp == 0 && temp != num) {
                divValue += temp;
            }
        }
        if (divValue == num) {
            result = true;
        } else {
            result = false;
        }
        return result;

    }
}