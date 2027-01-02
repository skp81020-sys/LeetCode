class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        int lo=0;
        int hi=n-k;
        k=k%n;
        // while(hi < n ){
        //     int temp=nums[lo];
        //     nums[lo]=nums[hi];
        //     nums[hi]=te"mp;
        //     lo++;
        //     hi++;
        // }
        // if(n < k) return;
        int ans[]=new int[n];
        int a=0;
        for(int i=n-k;i<n;i++){
            ans[a++]=nums[i];
        }

        for(int i=0;i<n-k;i++){
              ans[a++]=nums[i];
        }

        for(int i=0;i<n;i++){
            nums[i]=ans[i];
        }
    }
}