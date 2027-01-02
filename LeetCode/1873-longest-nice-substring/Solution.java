class Solution {
    public String longestNiceSubstring(String s) {
        return helperfun(s, 0, s.length() - 1);
    }

    public static String helperfun(String s, int start, int end) {

        if (end - start + 1 < 2) {
            return "";
        }

        String sub = s.substring(start, end + 1);

        for (int i = start; i <= end; i++) {

            char ch = s.charAt(i);
            char opposite;

            if (Character.isLowerCase(ch)) {
                opposite = Character.toUpperCase(ch);
            } else {
                opposite = Character.toLowerCase(ch);
            }

            if (!sub.contains("" + opposite)) {

                String left = helperfun(s, start, i - 1);
                String right = helperfun(s, i + 1, end);

                if (left.length() >= right.length()) {
                    return left;
                } else {
                    return right;
                }
            }
        }

        return sub;
    }
}