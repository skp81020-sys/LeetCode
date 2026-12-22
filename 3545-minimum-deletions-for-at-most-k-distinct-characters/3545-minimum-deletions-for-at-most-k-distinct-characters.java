class Solution {
    public int minDeletion(String s, int k) {
        int fre[]=new int[26];

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            fre[ch-'a']++;
        }

        Arrays.sort(fre);
        
        for(int i=25;i>=0;i--){
            if(k==0) break;

            if(fre[i]!=0){
                fre[i]=0;
                k--;
            }
        }
        int ans=0;
        for(int i=0;i<26;i++){
            ans +=fre[i];
        }

        return ans;
    }
}