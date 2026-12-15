class Solution {
    public boolean validDigit(int n, int x) {
        int digits = 0;
        int temp = n;

        while(temp > 0){
            digits++;
            temp = temp/10;
        }

        boolean found = false;
        temp = n;

        while(temp > 0){
            int num = temp%10;
            if(num==x && digits==1){
                return false;
            }
            if(num == x){
                found = true;
            }
            temp = temp/10;
            digits--;
        }

        return found;
    }
}