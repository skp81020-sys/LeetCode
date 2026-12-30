class Solution {
    public boolean closeStrings(String word1, String word2) {
        int n=word1.length();
        int m=word2.length();

        if(m != n ) return false;

        int a[]=new int[26];
        int b[]=new int[26];

        for(int i=0;i<n;i++){
            char ch=word1.charAt(i);
            a[ch-'a']++;
        }

        for(int i=0;i<m;i++){
            char ch=word2.charAt(i);
            if(a[ch-'a']==0) return false;
            b[ch-'a']++;
        }

        PriorityQueue<Integer>  f=new PriorityQueue<>();
        PriorityQueue<Integer>  s=new PriorityQueue<>();

        for(int i=0;i<26;i++){
            if(a[i]!=0)   f.add(a[i]);
            if(b[i]!=0)   s.add(b[i]);
        } 

        while(!f.isEmpty()){
            int x=f.poll();
            int y=s.poll();
            if(x !=y) return false;
        }      
        return true;
    }
}