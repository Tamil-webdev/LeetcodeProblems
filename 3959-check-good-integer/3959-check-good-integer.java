class Solution {
    public boolean checkGoodInteger(int n) {
        int ssum=0;
        int dsum=0;

        while(n>0){
            int num = n%10;
            ssum+= Math.pow(num,2);
            dsum += num;

            n=n/10;
        }

        return ssum - dsum >= 50;
    }
}