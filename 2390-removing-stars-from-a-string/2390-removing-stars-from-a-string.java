class Solution {
    public String removeStars(String s) {
        Stack<Character> st=new Stack<>();

        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='*'){
                if(st.isEmpty()) return "";
                st.pop();
            }else st.push(ch);
        }

        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            char ch=st.pop();
            ans.append(ch);
        }
        ans.reverse();

        return ans.toString();


    }
}