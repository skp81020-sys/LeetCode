class Solution {
    void dfs(int node, List<Integer> index,boolean vis[], List<List<Integer>> adj){
        vis[node]=true;
        index.add(node);
        for(int i=0;i<adj.get(node).size();i++){
            int nebhiour=adj.get(node).get(i);
            if(!vis[nebhiour]){
                dfs(nebhiour,index,vis,adj);
            }
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<pairs.size();i++){
            int sr=pairs.get(i).get(0);
            int d=pairs.get(i).get(1);

            adj.get(sr).add(d);
            adj.get(d).add(sr);
        }
        char[]  result=s.toCharArray();
        boolean vis[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(vis[i]==false){
                List<Integer> indes=new ArrayList<>();
                dfs(i,indes,vis,adj);
                List<Character> ch=new ArrayList<>();
                for(int index : indes){
                    ch.add(result[index]);
                }
                Collections.sort(ch);
                Collections.sort(indes);


                for(int k=0;k<indes.size();k++){
                    result[indes.get(k)]=ch.get(k);
                }
            }
        }

        return new String(result);
    }
}