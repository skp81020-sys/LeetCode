class Solution {
    public int maxProfit(int[]  nums) {
        int p=0;
        int n=nums.length;
        int buy=nums[0];
        for(int i=1;i<n;i++){
            if(nums[i] >= buy){
                p=Math.max(p,nums[i]-buy);
            }else if(buy > nums[i]) buy=nums[i];
        }

        return p;
    }
}