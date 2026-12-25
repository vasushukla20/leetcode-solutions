class Solution {
    public int findTheWinner(int n, int k) {
        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            arr.add(i);
        }

        int m = 0;
        int count = n;
        int kk = k - 1;
        while (count != 1) {
            while (kk > 0) {
                m = (m + 1) % arr.size();
                kk--;
            }
            arr.remove(m);
            count--;
            m = m % arr.size();
            kk = k - 1;
        }
        return arr.get(0);
    }
}