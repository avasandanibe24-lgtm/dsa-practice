class Solution {

    class DSU {
        int[] parent;
        int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int pa = find(a);
            int pb = find(b);

            if (pa == pb) return;

            if (rank[pa] < rank[pb]) {
                parent[pa] = pb;
            } else if (rank[pa] > rank[pb]) {
                parent[pb] = pa;
            } else {
                parent[pb] = pa;
                rank[pa]++;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int ru = dsu.find(u);
            int rv = dsu.find(v);

            boolean possible = true;

            if (ru != rv) {

                for (int[] r : restrictions) {

                    int x = dsu.find(r[0]);
                    int y = dsu.find(r[1]);

                    if ((x == ru && y == rv) ||
                        (x == rv && y == ru)) {
                        possible = false;
                        break;
                    }
                }
            }

            if (possible) {
                dsu.union(u, v);
                ans[i] = true;
            }
        }

        return ans;
    }
}