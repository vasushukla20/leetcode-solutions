class Solution {
    public int[] frequencySort(int[] nums) {
        TreeMap<Integer, Integer> m = new TreeMap<>();
        for (int i = 0; i < nums.length; i++) {
            m.put(nums[i], m.getOrDefault(nums[i], 0) + 1);
        }
        List<Map.Entry<Integer, Integer>> l =
            new ArrayList<>(m.entrySet());
        l.sort((a, b) -> {
            if (a.getValue().equals(b.getValue())) {
                return Integer.compare(b.getKey(), a.getKey());
            }
            return Integer.compare(a.getValue(), b.getValue());
        });

        int o = 0;

        for (Map.Entry<Integer, Integer> e : l) {
            for (int i = 0; i < e.getValue(); i++) {
                nums[o++] = e.getKey();
            }
        }

        return nums;
    }
}