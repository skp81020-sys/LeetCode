class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        long first=0;
        long second=0;

        for(int x : nums){
            if( first < Math.abs(x)){
                second=first;
                first=Math.abs(x);
            }else if (Math.abs(x)> second) {
                second =  Math.abs(x);
            
          }  
           
        }
         
       return first * second * 100000L;
    }
}