class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;

        for(int i=0;i<n;i++){
            if(nums[i]==0){
                int j=0;
                for(j=i+1;j<n;j++){
                    if(nums[j] !=0) break;
                }
                if(j < n ){
                    nums[i]=nums[j];
                    nums[j]=0;
                }
                
            }
        }
    }
}