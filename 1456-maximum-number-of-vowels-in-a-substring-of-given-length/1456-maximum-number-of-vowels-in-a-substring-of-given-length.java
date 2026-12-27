class Solution {
    public int maxVowels(String s, int k) {
        HashSet<Character> hs=new HashSet<>();
        hs.add('a');
        hs.add('e');
        hs.add('i');
        hs.add('o');
        hs.add('u');

        int ans=0;
        int n=s.length();
        int curr=0;
        for(int i=0;i<k;i++){
            if(hs.contains(s.charAt(i))) curr++;
        }
        int a=0;
          ans=Math.max(ans,curr);
        for(int i=k;i<n;i++){
            if(hs.contains(s.charAt(a++))) curr--;
            if(hs.contains(s.charAt(i))) curr++;
             ans=Math.max(ans,curr);

        }

        return ans;

    }
}