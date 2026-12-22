class Solution {
    public int totalFruit(int[] fruits) {
        // int left = 0;
        HashMap<Integer, Integer> result = new HashMap<>();
        int left = 0;
        int count = 0;
        for (int right = 0; right < fruits.length; right++) {
            result.put(fruits[right],
                    result.getOrDefault(fruits[right], 0) + 1);
            while (result.size() > 2) {
                result.put(fruits[left], result.get(fruits[left]) - 1);
                if(result.get(fruits[left]) == 0){
                    result.remove(fruits[left]);
                }
                left++;
          
            }
            count = Math.max(count, right - left + 1);
        }

        return count;
    }
}