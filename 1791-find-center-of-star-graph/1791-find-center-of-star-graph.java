class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length +1 ;
        

        ArrayList<List<Integer>> adj =new ArrayList<>();
        for(int i=0;i<n+1;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int sourc=edges[i][0];
            int des=edges[i][1];
            adj.get(sourc).add(des);
            adj.get(des).add(sourc);

        }

        for(int i=1;i<=n;i++){
            if(adj.get(i).size()==n-1) return i;
        }
        return -1;

    }
}