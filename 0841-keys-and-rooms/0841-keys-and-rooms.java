class Solution {
    void dfs(List<List<Integer>> rooms ,boolean vis[],int i){
        vis[i]=true;

        for(int j=0;j<rooms.get(i).size();j++){
            int n=rooms.get(i).get(j);
            if(!vis[n])  dfs(rooms,vis,n);
           
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean vis[]=new boolean[n];
        dfs(rooms,vis,0);
        for(int i=0;i<n;i++){
            if(vis[i]==false) return false;
        }

        return true;
    }
}