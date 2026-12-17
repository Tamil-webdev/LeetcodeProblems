class Solution {
    public int diagonalSum(int[][] A) {
        // int sum=0;
        // int n = mat.length;
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<n;j++){
        //         if(i==j || i+j == n-1){
        //             sum += mat[i][j];
        //         }
        //     }
        // }
        // return sum;

        int sum=0,j2=A.length-1;
        for(int i=0;i<A.length;i++) {
            if(i==j2) sum+=A[i][i];
            else sum+=A[i][i]+A[i][j2];
            j2--;
        }
        return sum;
    }
}