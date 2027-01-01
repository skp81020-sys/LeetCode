class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        List<Integer> a=new ArrayList<>();
        int n=spells.length;
        int m=potions.length;
        Arrays.sort(potions);

        for(int i=0;i<n;i++){
            int count=0;
            // for(int j=m-1;j>=0;j--){
            //     if((long)(potions[j] * spells[i]) >= success) count++;
            //     else break;
            // }
            int lo=0;
            int hi=m-1;
            int ans=0;
            while(lo <= hi){
                int mid=lo+(hi-lo)/2;
                if((long) potions[mid] * spells[i] >= success){
                    ans=mid;
                    hi=mid-1;

                }else lo=mid+1;
            }
            a.add(m-lo);
        }

        int x=a.size();
        int ans[]=new int[x];

        for(int i=0;i<x;i++){
            ans[i]=a.get(i);
        }

        return ans;

    }
}