class Solution {
    public double average(int[] salary) {
        int max = salary[0];
        int min = salary[0];
        int sum=0;

        for(int i=0;i<salary.length;i++){
            max = Math.max(max, salary[i]);
            min = Math.min(min, salary[i]);
            sum += salary[i];
        }

        return (double) (sum-min-max)/(salary.length - 2);
    }
}