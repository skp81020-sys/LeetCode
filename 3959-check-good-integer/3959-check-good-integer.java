class Solution {
    // digit sum
    int digitSum(int n){
        int sum=0;
        while(n > 0){
            sum +=n%10;
            n= n/10;       
        }

        return sum;
    }

     int  squresum(int n){
        int sq=0;
        while(n > 0){
            int r=n%10;
            sq +=r*r;
            n= n/10;       
        }
        return sq;
    }
    public boolean checkGoodInteger(int n) {
        int a=digitSum(n);
        int b=squresum(n);

        if((b-a) >=50) return true;
        return false;
    }
}