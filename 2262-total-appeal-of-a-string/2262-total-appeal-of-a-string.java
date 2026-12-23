class Solution {
    public long appealSum(String s) {
        long ans=0;
        int fre[]=new int[26];
        Arrays.fill(fre,-1);
        int n=s.length();
        for(int i=0;i<s.length();i++){
            int index=fre[s.charAt(i)-'a'];
            ans += (long)  (i-index ) * (n-i);
            fre[s.charAt(i)-'a']=i;
        }

        return ans;
    }
}