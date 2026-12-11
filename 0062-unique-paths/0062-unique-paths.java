class Solution {
    int memo[][];
    int uniquPath(int i,int j,int n,int m){
        if(i==n || j==m) return 0;
        if(i==n-1 && j==m-1){
            return 1;
        }
        if(memo[i][j] !=-1) return memo[i][j];

         return  memo[i][j]=uniquPath(i+1,j,n,m) +  uniquPath(i,j+1,n,m);
    }
    public int uniquePaths(int m, int n) {
        memo=new int[m+1][n+1];

        for(int i=0;i<m;i++){
            Arrays.fill(memo[i],-1);
        }
       return uniquPath(0,0,m,n);
    }
}