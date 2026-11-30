class Solution {
    public int differenceOfSum(int[] nums) {
        int sum =0;
        int digitSum =0;
        for(int i=0;i<nums.length;i++){
            sum +=nums[i];
            int n=nums[i];
            while(n > 0 ){
                int r=n%10;
                digitSum +=r;
                n=n/10;
            }
        }
        return sum - digitSum;
    }
}