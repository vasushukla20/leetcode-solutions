class Solution {
    public int findMinimumTime(int[][] tasks) {
        int r = tasks.length;
        for (int i = 0; i < r; i++) {
            for (int j = i + 1; j < r; j++) {
                if (tasks[i][1] > tasks[j][1]) {
                    int[] temp = tasks[i];
                    tasks[i] = tasks[j];
                    tasks[j] = temp;
                }
            }
        }
        int t = tasks[r - 1][1];
        int[] arr1 = new int[t + 1];
        int ans = 0;
        for (int i = 0; i < r; i++) {
            int start = tasks[i][0];
            int end = tasks[i][1];
            int duration = tasks[i][2];
            int count = 0;
            for (int j = end; j >= start; j--) {
                if (arr1[j] == 1) {
                    count++;
                }
            }
            int remaining = duration - count;
            for (int j = end; j >= start && remaining > 0; j--) {
                if (arr1[j] == 0) {
                    arr1[j] = 1;
                    remaining--;
                    ans++;
                }
            }
        }

        return ans;
    }
}