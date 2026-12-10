class Solution {
    int n;
    int memo[][];
    // int ofset;
    int isLength(int i,int nums[],int prev){
        if(i==n) return 0;
        
        if(memo[i][prev+1] !=-1) return memo[i][prev+1];

         if (prev != -1 && nums[prev] >= nums[i]) {
            return isLength(i+1,nums,prev);
        }
        
        int a=1 + isLength(i+1,nums,i);
        int b=isLength(i+1,nums,prev);

        return memo[i][prev+1]=Math.max(a,b);
    }
    public int lengthOfLIS(int[] nums) {
        n=nums.length;
        // ofset=10001;
        memo=new int[n][n+1];
        for(int i=0;i<n;i++){
            Arrays.fill(memo[i],-1);
        }
        return isLength(0,nums,-1);
    }
}