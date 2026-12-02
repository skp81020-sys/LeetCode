class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int ans[]=new int[n];
        Arrays.fill(ans,Integer.MAX_VALUE);
         int  temp[]=new int[n];
        Arrays.fill(temp,Integer.MAX_VALUE);
        ans[src]=0;
        temp[src]=0;
        for(int i=0;i<k+1;i++){
            for(int j=0;j<flights.length;j++){
                int s=flights[j][0];
                int d=flights[j][1];
                int wt=flights[j][2];

                if(ans[s] != Integer.MAX_VALUE && temp[d] > ans[s]+wt){
                    temp[d]=  ans[s]+wt;
                }
            }
            // copy tempvalu to the ans
            for(int l=0;l<n;l++){
                ans[l]=temp[l];
            }
        }
        if(ans[dst]==Integer.MAX_VALUE) return -1;
        return ans[dst];
    }
}