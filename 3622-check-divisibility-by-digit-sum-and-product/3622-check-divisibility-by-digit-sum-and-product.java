class Solution {
    int  digit(int n){
        int sum =0;

        while(n >0){
            sum +=n%10;
            n=n/10;
        }

        return sum;
    }

    // product 
    int  product(int n){
        int  p =1;

        while(n >0){
             p *=n%10;
            n=n/10;
        }

        return  p;
    }
    public boolean checkDivisibility(int n) {
        int a=digit(n);
        int b=product(n);
        if(n % (a+b)==0) return true;
        return  false;
    }
}