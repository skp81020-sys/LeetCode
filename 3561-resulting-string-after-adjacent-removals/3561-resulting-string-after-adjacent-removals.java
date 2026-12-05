class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int len=ans.length();
            if(len > 0 ){
                char p=ans.charAt(len-1);
                int diff=Math.abs(p-ch);
                if(diff==1 || diff==25){
                    ans.deleteCharAt(len - 1);
                    continue;
                }
            }
            ans.append(ch);
        }

        return ans.toString();
    }
}