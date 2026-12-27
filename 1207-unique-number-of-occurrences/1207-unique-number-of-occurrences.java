class Solution {
    public boolean uniqueOccurrences(int[] nums) {
        HashMap<Integer,Integer> hs =new HashMap<>();

        for(int i=0;i<nums.length;i++){
            hs.put(nums[i],hs.getOrDefault(nums[i],0)+1);
        }

        int fre[]=new int[1001];

        for(int num : hs.keySet()){
            int number=hs.get(num);
            fre[number]++;
        }

        for(int i=0;i<1001;i++){
            if(fre[i] >1) return false;
        }

        return true;
    }
}