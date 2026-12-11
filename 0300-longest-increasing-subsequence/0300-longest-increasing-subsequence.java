class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int ans[]=new int[n];
         Arrays.fill(ans, 1);
        // ans[0]=1;
        int p=1;
        for(int i=1;i<n;i++){
            for(int j=i-1;j>=0;j--){
                if(nums[j] < nums[i]){
                    ans[i]=Math.max(ans[i],ans[j]+1);
                }
            }
            p=Math.max(p,ans[i]);
        }

        return p;
    }
}