class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String temp="";
        if(temp==s) return true;
        for(int i=0;i<words.length;i++){
            temp += words[i];
            if(s.equals(temp)) return true;
            if(temp.length() > s.length()) return false;
        }

        return false;
    }
}