class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int lo=0;
        int ans=0;
        int zero=0;

        for(int right=0;right<n;right++){
            if(nums[right]==0){
                zero++;
            }
            while(zero > k ){
                if(nums[lo] == 0 ) zero--;
                lo++;
            }

            ans =Math.max(ans,right-lo+1);
        }
        return ans;
    }
}