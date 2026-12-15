class Solution {
    public int subtractProductAndSum(int n) {
        int sum=0;
        int product=1;
        int temp = n;

        while(temp>0){
            sum += temp%10;
            temp = temp/10;
        }

        temp = n;

        while(temp > 0){
            product *= temp%10;
            temp = temp/10;
        }

        return (product - sum);
    }
}