class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double ans=Integer.MIN_VALUE;
        double sum=0;
        int n=nums.length;
        if( k > n ) return 0;
        for(int i=0;i<k;i++){
            sum +=nums[i];
        }
        int a=0;
        for(int i=k;i<n;i++){
            ans=Math.max(ans,sum/k);
            sum +=nums[i];
            sum -=nums[a++];
        }

          ans=Math.max(ans,sum/k);

          return ans;
    }
}