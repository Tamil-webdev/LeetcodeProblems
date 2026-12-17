class Solution {
    public boolean searchMatrix(int[][] a, int target) {
        int r = a.length;
        int c = a[0].length;

        int i=0,j=c-1;
        while(i<r && j>=0){
            int val = a[i][j];
            if(target > val){
                i++;
            }
            else if(target < val){
                j--;
            }
            else{
                return true;
            }
        }

        return false;
    }
}