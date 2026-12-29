import java.util.HashMap;
import java.util.Map;

class Solution {

    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        Map<Integer, Integer> first = new HashMap<>();
        int maxDegree = 0;
        int minLength = nums.length;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            first.putIfAbsent(num, i);
            int freq = count.getOrDefault(num, 0) + 1;
            count.put(num, freq);

            if (freq > maxDegree) {
                maxDegree = freq;
                minLength = i - first.get(num) + 1;
            } else if (freq == maxDegree) {
                minLength = Math.min(minLength, i - first.get(num) + 1);
            }
        }

        return minLength;
    }
}
