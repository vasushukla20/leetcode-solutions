class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer, Integer> m = new HashMap<>();
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            m.put(u, m.getOrDefault(u, 0) + 1);
            m.put(v, m.getOrDefault(v, 0) + 1);
            if (m.get(u) > 1) return u;
            if (m.get(v) > 1) return v;
        }
        return -1;
    }
}