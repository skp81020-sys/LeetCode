class Solution {
    public int uniquePaths(int m, int n) {
         int N = m + n - 2;              // Fixed '+' sign instead of '-'
        int r = Math.min(m - 1, n - 1); // Pick smaller value for fewer iterations
        long res = 1;                   // Use long to prevent overflow during multiplication

        for (int i = 1; i <= r; i++) {
            res = res * (N - r + i) / i;
        }

        return (int) res;
    }
}