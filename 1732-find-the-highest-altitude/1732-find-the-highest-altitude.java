class Solution {
    public int largestAltitude(int[] gain) {
        int n=gain.length;
        int pre[]=new int[n+1];
        int ans=0;
        int sum =0;
        for(int i=1;i<n;i++){
            sum +=gain[i-1];
            ans =Math.max(ans,sum);
        }
        sum +=gain[n-1];
        ans =Math.max(ans,sum);

        return ans;
    }
}