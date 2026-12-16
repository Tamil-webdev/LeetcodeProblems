class Solution {
    public int smallestNumber(int n, int t) {
        while(true){
            if(getProduct(n)%t == 0){
                return n;
            }
            n++;
        }
    }

    public int getProduct(int num){
        int product = 1;
        while(num>0){
            product *= num%10;
            num = num/10;
        }
        return product;
    }
}