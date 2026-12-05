class Solution {
    HashMap<Integer,Integer> hs=new HashMap<>();
    public int climbStairs(int n) {
        if(n==1 || n==2){
            return n;
        }
        if(hs.containsKey(n)) return hs.get(n);
        int one =climbStairs( n-1);
        int two=climbStairs( n-2);

        hs.put(n,one+two);
        return one+two;
    }
}