class Solution {
    Map<Integer, Deque<Integer>> graph = new HashMap<>();
    List<int[]> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> indeg = new HashMap<>();
        Map<Integer, Integer> outdeg = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            outdeg.put(u, outdeg.getOrDefault(u, 0) + 1);
            indeg.put(v, indeg.getOrDefault(v, 0) + 1);

            indeg.putIfAbsent(u, indeg.getOrDefault(u, 0));
            outdeg.putIfAbsent(v, outdeg.getOrDefault(v, 0));
        }

        int start = pairs[0][0];

        for (int node : outdeg.keySet()) {
            if (outdeg.get(node) - indeg.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < path.size(); i++) {
            ans[i] = path.get(i);
        }

        return ans;
    }

    private void dfs(int u) {
        Deque<Integer> neighbors = graph.get(u);

        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pollFirst();
            dfs(v);
            path.add(new int[]{u, v});
        }
    }
}