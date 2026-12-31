class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            pq.offer(nums[i]);

            while(pq.size() > k ){
                pq.poll();
            }
        }

        return pq.poll();
    }
}