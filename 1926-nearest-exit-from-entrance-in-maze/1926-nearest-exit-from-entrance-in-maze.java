class Solution {
    int dir[][]={
        {1,0},{0,1},{-1,0},{0,-1}
    };
    class pair{
        int i;
        int j;
        int ans;
        pair(int i,int j,int ans){
            this.i=i;
            this.j=j;
            this.ans=ans;
        }
    }
    public int nearestExit(char[][] maze, int[] entrance) {
        Queue<pair> q=new LinkedList<>();
        q.offer(new pair(entrance[0],entrance[1],0));
        int n=maze.length;
        int m=maze[0].length;
         maze[entrance[0]][entrance[1]] = '+';

        // int  m=Integer.MAX_VALUE;
        while(!q.isEmpty()){
            pair p=q.poll();
            int i=p.i;
            int j=p.j;
            int ans=p.ans;
            for(int k=0;k<4;k++){
                int ni=dir[k][0]+i;
                int nj=dir[k][1]+j;
               
               
                if(ni < n && nj < m && ni >=0 && nj >=0 && maze[ni][nj]=='.'){
                     if(ni==0 || nj==0 || ni==n-1 || nj==m-1){
                            return ans+1;
                     }
                     q.offer(new pair(ni,nj,ans+1));
                     maze[ni][nj]='+';
                }
            }
        }

        return -1;
    }
}