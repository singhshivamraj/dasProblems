class Solution {
    public int findTheWinner(int n, int k) {
        ArrayList<Integer> result = new ArrayList<>();
        int count = 0;
        int remaining = n;
        for (int i = 1; i <= n; i++) {
            result.add(i);
        }
        int i = 0;
        while (remaining > 1) {
            count++;
            if (count == k) {
                result.remove(i);
                count = 0;
                remaining--;
                if (i == result.size()) {
                    i = 0;
                }
            } else {
                i = (i + 1) % result.size();
            }
        }
        return result.get(0);
    }
}