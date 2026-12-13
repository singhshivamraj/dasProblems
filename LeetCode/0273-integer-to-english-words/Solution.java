class Solution {
    public String numberToWords(int num) {
        String[] belowTen = {
                " ", "One", "Two", "Three", "Four",
                "Five", "Six", "Seven", "Eight", "Nine"
        };
        String[] belowNineteen = {
                "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen",
                "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
        };
        String[] belowNinety = {
                " ", "Ten", "Twenty", "Thirty", "Forty",
                "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
        };

        // String ans = " ";
        // String str = String.valueOf(num);

        if (num == 0) {
            return "Zero";
        }
        if (num < 10) {
            return belowTen[num];
        }

        if (num < 20) {
            return belowNineteen[num - 10];
        }

        if (num < 100) {
            int tens = num / 10;
            int unit = num % 10;

            if (unit != 0) {
                return belowNinety[tens] + " " + belowTen[unit];
            } else {
                return belowNinety[tens];
            }
        }

        if (num < 1000) {
            int hundred = num / 100;
            int remaining = num % 100;

            String ans = belowTen[hundred] + " Hundred";

            if (remaining != 0) {
                ans += " " + numberToWords(remaining);
            }

            return ans;
        }

        if (num < 1000000) {
            int thousand = num / 1000;
            int remaining = num % 1000;

            String ans = numberToWords(thousand) + " Thousand";

            if (remaining != 0) {
                ans += " " + numberToWords(remaining);
            }

            return ans;
        }
        if (num < 1000000000) {
            int million = num / 1000000;
            int remaining = num % 1000000;

            String ans = numberToWords(million) + " Million";

            if (remaining != 0) {
                ans += " " + numberToWords(remaining);
            }

            return ans;
        }
        if (num >= 1000000000) {
            int billion = num / 1000000000;
            int remaining = num % 1000000000;

            String ans = numberToWords(billion) + " Billion";

            if (remaining != 0) {
                ans += " " + numberToWords(remaining);
            }

            return ans;
        }
        return "";

    }
}