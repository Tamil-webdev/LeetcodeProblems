class Solution {
    public int mirrorDistance(int n) {
        int temp = n;
        int rev=0;

        while(temp > 0){
            int num = temp%10;
            rev = (rev*10)+num;
            temp = temp/10;
        }

        temp = n;

        return Math.abs(n - rev);
    }
}