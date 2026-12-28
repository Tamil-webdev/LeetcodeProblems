import java.util.Arrays;

class Solution {

    public int minLights(int[] lights) {
        int n = lights.length;

        int[] maxRight = new int[n];
        Arrays.fill(maxRight, -1);

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                maxRight[left] = Math.max(maxRight[left], right);
            }
        }

        int farthest = -1;
        int count = 0;

        for (int i = 0; i < n; i++) {
            farthest = Math.max(farthest, maxRight[i]);

            if (i > farthest) {
                count++;
                farthest = Math.min(n - 1, i + 2);
            }
        }

        return count;
    }
}
