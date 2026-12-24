class Solution {
    public String reverseWords(String s) {
       String[] str = s.trim().split("\\s+");
        int n=str.length;
        int lo=0;
        int hi=n-1;

        while(lo < hi ){
            String temp=str[lo];
            str[lo]=str[hi];
            str[hi]=temp;

            lo++;
            hi--;
        }
        
        String ans=String.join(" ",str);

        return ans;
    }
}