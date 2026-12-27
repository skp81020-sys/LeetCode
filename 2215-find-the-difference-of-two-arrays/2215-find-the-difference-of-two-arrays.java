class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;

        int fre1[]=new int[2001];
        int fre2[]=new int[2001];

        for(int i=0;i<n;i++){
            fre1[nums1[i]+1000]=1;
        }

        for(int i=0;i<m;i++){
            fre2[nums2[i]+1000]=1;
        }
        List<List<Integer>> ans =new ArrayList<>();
        ans.add(new ArrayList<>());
        ans.add(new ArrayList<>());

        for(int i=0;i<2001;i++){
            if(fre1[i] !=0 && fre2[i] ==0 ){
                ans.get(0).add(i-1000);
            }
        }

         for(int i=0;i<2001;i++){
            if(fre2[i] !=0 && fre1[i] ==0 ){
                ans.get(1).add(i-1000);
            }
        }

        return ans;

    }
}