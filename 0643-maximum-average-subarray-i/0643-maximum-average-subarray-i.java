class Solution {
    public double findMaxAverage(int[] arr, int k) {
        double sum=0;
        int n = arr.length;

        for(int i=0;i<k;i++){
            sum += arr[i];
        }

        int start=1;
        int end=k;
        double max=sum;

        while(end < n){
            sum = sum-arr[start-1];
            sum += arr[end];

            max = Math.max(max, sum);

            start++;
            end++;
        }

        return max/k;

    }
}