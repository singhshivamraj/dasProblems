class Solution {
    public long countSubstrings(String s, char c) {
        long count = findCount(s, c, 0);
        return count * (count + 1) / 2;
    }

    public long findCount(String s, char c, int i) {
        if (i == s.length()) {
            return 0;
        }

        if (s.charAt(i) == c) {
            return 1 + findCount(s, c, i + 1);
        }

        return findCount(s, c, i + 1);
    }
}