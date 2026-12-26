class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean fre[]=new  boolean[101];
        for(int i=0;i<bulbs.size();i++){
            int a=bulbs.get(i);
            if(fre[a]==true) fre[a]=false;
            else fre[a]=true;
        }
        List<Integer> ans=new ArrayList<>();

        for(int i=0;i<101;i++){
            if(fre[i]==true) ans.add(i);
        }

        return ans;
    }
}