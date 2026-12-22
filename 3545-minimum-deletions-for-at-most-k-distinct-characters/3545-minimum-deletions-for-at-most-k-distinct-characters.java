class Solution {
    class pair{
        char ch;
        int fre;
        pair(char ch ,int fre){
            this.ch=ch;
            this.fre=fre;
        }
    }
    public int minDeletion(String s, int k) {
     PriorityQueue<pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(b.fre, a.fre));
        HashMap<Character,Integer> hs=new HashMap<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            hs.put(ch,hs.getOrDefault(ch,0)+1);
        }

        for (char key : hs.keySet()) {
          pq.offer(new pair(key, hs.get(key)));
        }

        while(k > 0 && k < pq.size()){
            pq.poll();
            k--;
        }
        if(k >0 ) return 0;
        int ans =0;
        while(!pq.isEmpty()){
            pair a=pq.poll();
            ans +=a.fre;
        }

        return ans;
    }
}