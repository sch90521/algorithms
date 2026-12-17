package kt1;

import java.util.HashMap;
import java.util.Map;

public class Solution4 {
    public int subarraySum(int[] nums, long k) {
        Map<Long, Integer> prefixCounts = new HashMap<>();
        prefixCounts.put(0L, 1);

        long currentSum = 0;
        int count = 0;

        for (int num : nums) {
            currentSum += num;
            count += prefixCounts.getOrDefault(currentSum - k, 0);
            prefixCounts.put(currentSum, prefixCounts.getOrDefault(currentSum, 0) + 1);
        }

        return count;
    }
}

