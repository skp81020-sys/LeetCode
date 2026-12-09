class Solution {
     int n;
    int memo[][];
    int offset;
    int isTotal(int[] arr, int target,int i){
        // Base Case 
        if(i==n){
            if(target==0){
                return 1;
            }else return 0;
        }
        if(memo[i][target + offset] != -1) return memo[i][target + offset];
        int a=isTotal(arr,target +  arr[i] , i+1);
        int b=isTotal(arr,target -  arr[i] , i+1);
        
        
        return memo[i][target + offset]=a+b;
    }
    public int findTargetSumWays(int[]  arr, int target) {
       n=arr.length;
        int sum =0;
        for(int i=0;i<n;i++){
            sum +=arr[i];
        }
         
           
         offset = 2 * sum;
         memo = new int[n + 1][4 * sum + 1];
         
       if (Math.abs(target) > sum) {
                   return 0;
               }
             
        for(int i=0;i<n;i++){
            Arrays.fill(memo[i],-1);
        }
        return isTotal(arr,target,0); 
    }
}