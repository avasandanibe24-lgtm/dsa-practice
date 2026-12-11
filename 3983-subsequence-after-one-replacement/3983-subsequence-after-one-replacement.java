class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        int[] left = new int[n + 1];
        left[0] = -1;

        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            left[i + 1] = (j < m) ? j++ : m;
        }

        if (left[n] != m) return true;

        int[] right = new int[n + 1];
        right[n] = m;

        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            right[i] = (j >= 0) ? j-- : -1;
        }

        for (int i = 0; i < n; i++) {
            int l = left[i];
            int r = right[i + 1];

            if (l == m || r == -1) continue;

            if (r - l >= 2) return true;
        }

        return false;
    }
}