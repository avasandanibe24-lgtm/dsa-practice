class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] can = new boolean[128][128];

        for (char[] m : mappings) {
            can[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        long mod = 1000000007L;
        long base = 911382323L;

        long[] pow = new long[n + 1];
        long[] hash = new long[n + 1];

        pow[0] = 1;

        for (int i = 0; i < n; i++) {
            pow[i + 1] = (pow[i] * base) % mod;

            int val = 0;
            if (i < m) val = 1;

            hash[i + 1] = (hash[i] * base + val) % mod;
        }

        long target = 0;
        for (int i = 0; i < m; i++) {
            target = (target * base + 1) % mod;
        }

        for (int start = 0; start + m <= n; start++) {
            boolean ok = true;

            for (int j = 0; j < m; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(start + j);

                if (a != b && !can[a][b]) {
                    ok = false;
                    break;
                }
            }

            if (ok) return true;
        }

        return false;
    }
}