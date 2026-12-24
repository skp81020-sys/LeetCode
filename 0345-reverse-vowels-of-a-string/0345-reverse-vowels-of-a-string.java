class Solution {
    public String reverseVowels(String str) {
        HashSet<Character> s=new HashSet<>();
        s.add('a');
        s.add('e');
        s.add('i');
        s.add('o');
        s.add('u');
        s.add('A');
        s.add('E');
        s.add('I');
        s.add('O');
        s.add('U');

        int n=str.length();
        int lo=0;
        int hi=n-1;
        char[] arr = str.toCharArray();
        while(lo < hi ){
            while(  lo < hi && !s.contains(arr[lo]) ) lo++;
            while(lo < hi  && !s.contains(arr[hi]) ) hi--;
            char temp=arr[lo];
            arr[lo]=arr[hi];
            arr[hi]=temp;
            lo++;
            hi--;

        }
        String swapped = new String(arr);

        return swapped;
    }
}