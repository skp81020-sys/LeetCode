class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        if(n==1) return  0;
        long pre[]=new long[n];
        pre[0]=nums[0];
        for(int i=1;i<n;i++){
            pre[i] = pre[i-1]+nums[i];
        }

        long sum=pre[n-1];
        int ans=0;
        long m=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
           long a=pre[i]/(i+1);
             long b=0;
            if (i != n - 1) {
                b = (sum - pre[i]) / (n - i - 1);
            }
             
            long diff=Math.abs(a-b);
            if(m > diff){
                ans=i;
                m=diff;
            }
        }
        return ans;
    }
}