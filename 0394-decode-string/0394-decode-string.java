class Solution {
    public String decodeString(String s) {
        Stack<Character> st=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch==']'){
                StringBuilder re=new StringBuilder("");
                while(st.peek() !='['){
                    re.append(st.pop());
                }
                st.pop();
                int a = 0;
                int base = 1;
                while (!st.isEmpty() && Character.isDigit(st.peek())) {
                    a += (st.pop() - '0') * base;
                    base *= 10;
                }

                for(int k=0;k<a;k++){
                   for (int l = re.length() - 1; l >= 0; l--) {  
                        st.push(re.charAt(l));
                    }
                }

            }else st.push(ch);
        }

        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        ans.reverse();

        return ans.toString();
    }
}