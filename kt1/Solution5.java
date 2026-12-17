package kt1;

public class Solution5 {
    public long maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        long maxWater = 0;

        while (left < right) {
            long width = right - left;
            long h = Math.min(height[left], height[right]);
            maxWater = Math.max(maxWater, width * h);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }
}

