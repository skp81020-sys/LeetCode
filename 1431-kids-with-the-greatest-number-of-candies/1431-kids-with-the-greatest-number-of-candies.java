class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> ans =new ArrayList<>();
        int n=candies.length;
        int m=0;
        for(int i=0;i<n;i++){
            m=Math.max(m,candies[i]);
        }
        for(int i=0;i<n;i++){
            if(candies[i] + extraCandies >= m) ans.add(true);
            else ans.add(false);
        }
        return ans;
    }
}