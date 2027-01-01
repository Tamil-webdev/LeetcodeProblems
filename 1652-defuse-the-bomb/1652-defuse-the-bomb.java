class Solution {
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int[] result = new int[n];

        if(k==0) return new int[n];

        int sum=0;
        int window = Math.abs(k);

        for(int i=1;i<=window;i++){
            if(k>0){
                sum += code[i%n];
            }
            else{
                sum += code[(n-i)%n];
            }
        }

        for(int i=0;i<n;i++){
            result[i] = sum;

            if(k>0){
                sum -= code[(i+1)%n];
                sum += code[(i+window+1)%n];
            }
            else{
                sum -= code[(i-window+n)%n];
                sum += code[i];
            }
        }

        return result;
    }
}