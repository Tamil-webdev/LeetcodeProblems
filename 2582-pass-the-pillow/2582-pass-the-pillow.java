class Solution {
    public int passThePillow(int n, int time) {
        int passes = time /(n-1);
        int remainder = time%(n-1);

        if(passes%2 == 0){
            return 1+remainder;
        }
        else{
            return n-remainder;
        }
    }
}