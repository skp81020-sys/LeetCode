class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n=nums.length+1;
        int fre[]=new int[n];
        for(int i=0;i<n-1;i++){
            fre[nums[i]]++;
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=1;i<n;i++){
            if(fre[i] ==0){
                ans.add(i);
            }
        }

        return ans;
    }
}