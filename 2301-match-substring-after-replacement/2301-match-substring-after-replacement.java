class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
       HashMap<Character, Set<Character>> hs = new HashMap<>();
        int n=s.length();
        int m=sub.length();

        for(int i=0;i<mappings.length;i++){
            char a=mappings[i][0];
            char b=mappings[i][1];
             hs.computeIfAbsent(a, k -> new HashSet<>()).add(b);
        }

        int lo=0;
        int hi=m-1;
        for(int i=sub.length()-1;i<n;i++){
            int a=0;
            int flag=0;
            for(int j=lo;j<=hi;j++){
                char ch=s.charAt(j);
                char subc=sub.charAt(a);
                a++;
                 if(ch != subc && (!hs.containsKey(subc) || !hs.get(subc).contains(ch))){
                    flag=1;
                    break;
                }
            }
            if(flag==0) return true;
            lo++;
            hi++;
        }

        return false;
    }
}