class Solution {
    public int secondHighest(String s) {
        int digit[]=new int[10];

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int a=ch-'0';
                digit[a]++;
            }
        }

        int flag=0;
        for(int i=9;i>=0;i--){
            if(digit[i]!=0 && flag==0){
                flag=1;
            }else if(digit[i]!=0 && flag==1) return i;
        }

        return -1;
    }
}