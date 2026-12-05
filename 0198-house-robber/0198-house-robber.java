class Solution {
    // int ans=0;
    int n;
    int ans[];
    int fun(int i,int nums[]){
        if(i >= n  || i + 1 >n ) return 0;
        if(ans[i] !=-1) return ans[i];
        int a=nums[i] + fun(i+2,nums);
        int b=fun(i+1,nums); 

        return  ans[i]=Math.max(a,b);
    }
    public int rob(int[] nums) {
        n=nums.length;
        ans =new int[n];
        Arrays.fill(ans,-1);
       return  fun(0,nums);
         
    }
}