class Solution {
    public int[] asteroidCollision(int[]  nums) {
        Stack<Integer> s=new Stack<>();
        int n=nums.length;

        for(int i=0;i<n;i++){
              int a=nums[i];
              boolean flag=true;
            while (!s.isEmpty() && s.peek() > 0 && a < 0) {
                int b = s.peek();

                if (Math.abs(a) == Math.abs(b)) {
                    s.pop();      // both explode
                    flag = false; // 'a' is destroyed
                    break;        // stop checking further
                } else if (Math.abs(a) > Math.abs(b)) {
                    s.pop();      // 'b' explodes, keep 'flag = true' and continue loop
                } else {
                    flag = false; // 'a' is smaller so 'a' explodes, 'b' stays
                    break;        // stop checking further
                }
            }

             if (flag) {
                s.push(a); // push 'a' if it survived all collisions
            }
        } 

        int m=s.size();
        int ans[]=new int[m];
        for(int i=m-1;i>=0;i--){
            ans[i]=s.pop();
        }

        return ans;

    }
}