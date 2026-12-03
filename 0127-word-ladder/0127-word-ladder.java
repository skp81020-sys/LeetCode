class Solution {
    class Pair{
        String str;
        int i;
        Pair(String str , int i){
            this.i=i;
            this.str=str;
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> s=new HashSet<>();
        for(int i=0;i<wordList.size();i++){
            s.add(wordList.get(i));
        }
        if(!s.contains(endWord)) return 0;
        s.add(beginWord);

        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(beginWord,1));
        while(!q.isEmpty()){
            Pair p=q.poll();
            int index=p.i;
            String w=p.str;
            s.remove(w);
            if(w.equals(endWord)) return index;
            
            char[] temp=w.toCharArray();
            for(int i=0;i<temp.length;i++){
                char ch=temp[i];
                 for(char c='a';c<='z';c++){
                    temp[i]=c;
                    String newString=new String(temp);
                    if(s.contains(newString)){
                         s.remove(newString); 
                         q.add(new Pair(newString,index +1));
                    }
                 }
                 temp[i]=ch;
            }

        }

        return 0;
    }
}