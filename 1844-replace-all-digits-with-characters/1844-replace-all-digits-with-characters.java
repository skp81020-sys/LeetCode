class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans=new StringBuilder("");
        int n=s.length();
        ans.append(s.charAt(0));
        for(int i=1;i<n;i++){
            char ch=s.charAt(i);
            if(i %2 ==0){
                ans.append(ch);
            }else{
                int a = ch - '0'; 
               ans.append((char) (s.charAt(i - 1) + a));
            }
        }
        return ans.toString();
    }
}