package kt1;

import java.util.HashMap;
import java.util.Map;

public class Solution3 {
    public int totalFruit(int[] items) {
        Map<Integer, Integer> counts = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < items.length; right++) {
            counts.put(items[right], counts.getOrDefault(items[right], 0) + 1);

            while (counts.size() > 2) {
                int leftItem = items[left];
                counts.put(leftItem, counts.get(leftItem) - 1);
                if (counts.get(leftItem) == 0) {
                    counts.remove(leftItem);
                }
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}

