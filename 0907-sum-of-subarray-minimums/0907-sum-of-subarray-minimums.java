class Solution {
    public int sumSubarrayMins(int[] nums) {
        int n=nums.length;
        int nsl[]=new int[n];
        int nsr[]=new int[n];
        int mod=1000000007;
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<n;i++){
            while(!s.isEmpty() &&  nums[s.peek()] > nums[i]){
                s.pop();
            }

            if(s.isEmpty()) nsl[i]=-1;
            else nsl[i]=s.peek();

            s.push(i);
        }

        s.clear();
        // fill he nsr int the Questions 
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() &&  nums[s.peek()] >= nums[i]){
                s.pop();
            }
            if(s.isEmpty()) nsr[i]=n;
            else nsr[i]=s.peek();
            s.push(i);
        }

        long ans=0;
        for(int i=0;i<n;i++){
           long count = (long) (i - nsl[i]) * (nsr[i] - i);
            ans = (ans + (count % mod) * nums[i]) % mod;

        }

        return (int)(ans%mod);
    }
}