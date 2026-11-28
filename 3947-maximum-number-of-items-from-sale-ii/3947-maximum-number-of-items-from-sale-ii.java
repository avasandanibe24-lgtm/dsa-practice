import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];
        for (int[] it : items) cnt[it[0]]++;

        // M[v] = number of items whose factor is a multiple of v
        int[] M = new int[n + 1];
        for (int v = 1; v <= n; v++) {
            for (int k = v; k <= n; k += v) {
                M[v] += cnt[k];
            }
        }

        // encode (price, d) into one long so we can sort primitives quickly
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            long d = M[items[i][0]] - 1;
            arr[i] = ((long) items[i][1] << 20) | d;   // d < 2^20 since n <= 1e5
        }
        Arrays.sort(arr);

        long pm = arr[0] >> 20;
        long R = budget;
        long doubles = 0;

        for (int i = 0; i < n; i++) {
            long p = arr[i] >> 20;
            long d = arr[i] & ((1L << 20) - 1);
            if (p >= 2 * pm) break;
            long t = Math.min(d, R / p);
            doubles += t;
            R -= t * p;
            if (t < d) break;
        }

        return (int) (2 * doubles + R / pm);
    }
}