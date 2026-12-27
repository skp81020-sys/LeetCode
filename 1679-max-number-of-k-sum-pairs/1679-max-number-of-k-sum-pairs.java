class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int n=nums.length;

        int lo=0;
        int hi=n-1;
        int ans=0;
        while(lo < hi ){
            if(nums[lo] + nums[hi] ==k ) {
                ans++;
                lo++;
                hi--;
            }
            else if(nums[lo] + nums[hi] < k ) lo++;
            else hi--;
        }
        return ans;
    }
}