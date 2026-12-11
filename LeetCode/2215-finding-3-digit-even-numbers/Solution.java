
import java.util.*;

class Solution {
    public int[] findEvenNumbers(int[] digits) {
        HashSet<Integer> result = new HashSet<>();

        findNumber(digits, 0, -1, -1, 0, 0, result);

        int[] ans = new int[result.size()];
        int index = 0;

        for (int num : result) {
            ans[index++] = num;
        }

        Arrays.sort(ans);
        return ans;
    }

    public void findNumber(int[] digits, int pos,
                           int firstIndex, int secondIndex,
                           int num1, int num2,
                           HashSet<Integer> result) {

        if (pos == 0) {
            for (int i = 0; i < digits.length; i++) {
                if (digits[i] != 0) {
                    findNumber(digits, 1, i, -1,
                               digits[i], 0, result);
                }
            }
        }
        else if (pos == 1) {
            for (int j = 0; j < digits.length; j++) {
                if (j != firstIndex) {
                    findNumber(digits, 2, firstIndex, j,
                               num1, digits[j], result);
                }
            }
        }
        else if (pos == 2) {
            for (int k = 0; k < digits.length; k++) {
                if (k != firstIndex && k != secondIndex &&
                    digits[k] % 2 == 0) {

                    int num = num1 * 100 + num2 * 10 + digits[k];
                    result.add(num);
                }
            }
        }
    }
}
