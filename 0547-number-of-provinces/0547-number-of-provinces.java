class Solution {
    void dfs(int i,int[][] nums,boolean vis[]){
        vis[i]=true;

        for(int j=0;j<nums[i].length;j++){
            if(!vis[j] && nums[i][j]==1){
                dfs(j,nums,vis);
            }
        }
    }
    public int findCircleNum(int[][]  nums) {
        int n=nums.length;

        boolean vis[]=new boolean[n];
        int ans=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                ans++;
                dfs(i,nums,vis);
            }
        }

        return ans;
    }
}