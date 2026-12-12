class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int a=100000;
         
        long m=Integer.MIN_VALUE;
        int n=nums.length;
        
 
            long b=Math.abs( (long) nums[0] * nums[1] * a);
            long c=Math.abs( (long) nums[0] * nums[n-1] * a);
            long d=Math.abs( (long) nums[n-1] * nums[n-2] * a);
            m=Math.max(m,b);
             m=Math.max(m,c);
              m=Math.max(m,d);
        

        return m;
    }
}