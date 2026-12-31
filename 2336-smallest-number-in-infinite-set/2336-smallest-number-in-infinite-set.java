class SmallestInfiniteSet {
    PriorityQueue<Integer> p;
    HashSet<Integer> s;
    public SmallestInfiniteSet() {
        p=new PriorityQueue<>();
        s=new HashSet<>();
        for(int i=1;i<2000;i++){
            p.offer(i);
            s.add(i);
        }
    }
    
    public int popSmallest() {
        if(p.isEmpty()) return  -1;
        int a=p.poll();
        s.remove(a);
        return a;
    }
    
    public void addBack(int num) {
         if(!s.contains(num)){
            s.add(num);
            p.offer(num);
         }
    }
}

/**
 * Your SmallestInfiniteSet object will be instantiated and called as such:
 * SmallestInfiniteSet obj = new SmallestInfiniteSet();
 * int param_1 = obj.popSmallest();
 * obj.addBack(num);
 */