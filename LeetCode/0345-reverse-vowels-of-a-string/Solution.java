class Solution {
    public String reverseVowels(String s) {
        int left = 0;
        int right = s.length() - 1;
        char temp;
        char[] arr = s.toCharArray();

        while (left < right) {

            char ch = arr[left];

            if (!(ch == 'a' || ch == 'A' || ch == 'e' || ch == 'E' ||
                  ch == 'i' || ch == 'I' || ch == 'o' || ch == 'O' ||
                  ch == 'u' || ch == 'U')) {

                left++;

            } 
            else if (!(arr[right] == 'a' || arr[right] == 'A' ||
                       arr[right] == 'e' || arr[right] == 'E' ||
                       arr[right] == 'i' || arr[right] == 'I' ||
                       arr[right] == 'o' || arr[right] == 'O' ||
                       arr[right] == 'u' || arr[right] == 'U')) {

                right--;

            } 
            else {
                temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        return new String(arr);
    }
}