class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        HashMap<String,Integer> hs=new HashMap<>();

        for(int i=0;i<n;i++){
            String s=arr[i];
            hs.put(s,hs.getOrDefault(s,0)+1);
        }

        for(int i=0;i<n;i++){
              String s=arr[i];
              if(hs.get(s)==1){
                k--;
                if(k==0) return s;
              }
        }

        return "";
    }
}