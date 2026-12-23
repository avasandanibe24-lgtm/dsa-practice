class Solution {
    public long appealSum(String s) {
        long total = 0;
        long appealEndingHere = 0;
        int[] lastSeen = new int[26];
        java.util.Arrays.fill(lastSeen, -1);

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            // New substrings ending at i gain this character unless it
            // already appeared in the substring.
            appealEndingHere += i - lastSeen[c];
            total += appealEndingHere;

            lastSeen[c] = i;
        }

        return total;
    }
}