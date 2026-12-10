class Solution {
    public boolean canPartition(int[] arr) {
        int sum=0;
        for(int num : arr){
            sum  +=num;
        }
        int n=arr.length;
        if(sum % 2 !=0) return false;
        sum =sum/2;
        boolean dp[][]=new boolean[n+1][sum+1];
        // base case
        dp[n][0]=true;
        
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<=sum;j++){
                if(arr[i] > j ){
                     dp[i][j]=dp[i+1][j];;
                }else {
                    boolean a=dp[i+1][j-arr[i]];
                    boolean b=dp[i+1][j];
                    dp[i][j]=a || b;
                }
            }
        }
        
        return dp[0][sum];
    }
}