class Solution {
    public boolean canFinish(int n, int[][] pre) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
               for(int i=0;i<n;i++){
                   adj.add(new ArrayList<>());
               }

               for(int i=0;i<pre.length;i++){
                   int source =pre[i][1];
                   int des=pre[i][0];

                   adj.get(source).add(des);
               }
               
               int in[]=new int[n];
                      ArrayList<Integer>  ans=new ArrayList<>();
                      for(int i=0;i<n;i++){
                          for(int j=0;j<adj.get(i).size();j++){
                              int nebhoiur=adj.get(i).get(j);
                              in[nebhoiur]++;
                          }
                      }
                      Queue<Integer> q=new LinkedList<>();
                      for(int i=0;i<n;i++){
                          if(in[i]==0){
                              q.add(i);
                          }
                      }

                      while(!q.isEmpty()){
                          int node=q.poll();
                          ans.add(node);
                          for(int i=0;i<adj.get(node).size();i++){
                              int nebhiour=adj.get(node).get(i);
                              in[nebhiour]--;
                              if(in[nebhiour] ==0) q.add(nebhiour);
                          }
                      }
                      
                      for(int i=0;i<n;i++){
                          if(in[i] !=0 ) return false;
                      } 
                      
                      return true;
    }
}