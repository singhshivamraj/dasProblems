class Solution {
    public int firstUniqueFreq(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i]) == true) {
                int count = map.get(nums[i]);
                map.put(nums[i], count + 1);
            } else {
                map.put(nums[i], 1);
            }
        }
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();

        for (int key : map.keySet()) {
            int count = map.get(key);

            if (set.contains(count) == true) {
                duplicate.add(count);
            } else {
                set.add(count);
            }
        }

        for (int num : nums) {
            int count = map.get(num);

            if (!duplicate.contains(count)) {
                return num;
            }
        }

        return -1;
    }
}