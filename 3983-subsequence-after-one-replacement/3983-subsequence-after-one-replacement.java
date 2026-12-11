class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        // suf[k] = largest start index in t for s[k..n-1], or -1 if impossible
        int[] suf = new int[n + 1];
        suf[n] = m;

        int j = m - 1;
        for (int k = n - 1; k >= 0; k--) {
            while (j >= 0 && t.charAt(j) != s.charAt(k)) {
                j--;
            }
            if (j >= 0) {
                suf[k] = j;
                j--;
            } else {
                suf[k] = -1;
            }
        }

        // pre = smallest end index in t for s[0..i-1]
        int pre = -1;
        for (int i = 0; i < n; i++) {
            // Check if at least one char in t lies strictly between pre and suf[i + 1]
            if (suf[i + 1] != -1 && suf[i + 1] - pre >= 2) {
                return true;
            }

            // Advance pre to match s[i] in t so s[0..i] can be a prefix match
            int k = pre + 1;
            while (k < m && t.charAt(k) != s.charAt(i)) {
                k++;
            }
            if (k == m) {
                break;
            }
            pre = k;
        }

        return false;
    }
}