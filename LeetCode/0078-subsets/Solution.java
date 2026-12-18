import java.util.*;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> l = new ArrayList<>();//creatino of list 
        next(0, nums.length, l, new ArrayList<>(), nums);

        return l;
    }

    void next(int i, int n, List<List<Integer>> a,
              List<Integer> b, int[] nums) {

        a.add(new ArrayList<>(b));

        if (i == n) {
            return;
        }

        for (int j = i; j < n; j++) {
            b.add(nums[j]);

            next(j + 1, n, a, b, nums);

            b.remove(b.size() - 1);
        }
    }
}