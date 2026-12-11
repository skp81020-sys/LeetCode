class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n=text1.length();
        int m=text2.length();

        int dp[][]=new int[n+1][m+1];

        for(int i=0;i<=n;i++){
            for(int j=0;j<=m;j++){
                if(i==n  || j==m){
                    dp[i][j]=0;
                }
            }
        }

        for(int i=n-1;i>=0;i--){
            for(int j=m-1;j>=0;j--){
                char ch1=text1.charAt(i);
                char ch2=text2.charAt(j);

                if(ch1==ch2){
                    dp[i][j]=1 + dp[i+1][j+1];
                }else {
                    int a=dp[i+1][j];
                    int b=dp[i][j+1];

                    dp[i][j]=Math.max(a,b);
                }

            }
        }


        return dp[0][0];
    }
}