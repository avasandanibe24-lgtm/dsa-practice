class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n - 1, i + v) + 1]--;
            }
        }

        boolean[] lit = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            lit[i] = active > 0;
        }

        int count = 0;
        for (int i = 0; i < n; ) {
            if (lit[i]) {
                i++;
            } else {
                count++;
                i += 3;
            }
        }
        return count;
    }
}