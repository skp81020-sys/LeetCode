class Solution {
    public int findUnsortedSubarray(int[] nums) {
       int n = nums.length;
        int maxSoFar = Integer.MIN_VALUE;
        int right = -1;

        // Rightmost index that is smaller than some element before it
        for (int i = 0; i < n; i++) {
            if (nums[i] < maxSoFar) {
                right = i;
            } else {
                maxSoFar = nums[i];
            }
        }

        // Array is already sorted
        if (right == -1) {
            return 0;
        }

        int minSoFar = Integer.MAX_VALUE;
        int left = n;

        // Leftmost index that is larger than some element after it
        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] > minSoFar) {
                left = i;
            } else {
                minSoFar = nums[i];
            }
        }

        return right - left + 1;
    }
}