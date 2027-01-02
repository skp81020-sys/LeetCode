class Solution {
    public int removeDuplicates(int[] nums) {
        HashMap<Integer,Integer> hs=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hs.put(nums[i],hs.getOrDefault(nums[i],0)+1);
        }
        int a=0;
        int n=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(n==nums[i]) continue;
            else n=nums[i];
            int fre=hs.get(nums[i]);
            if(fre==1){
                nums[a++]=n;
            }else if(fre >1){
                  nums[a++]=n;
                  nums[a++]=n;
            }
        }
        return a;
    }
}