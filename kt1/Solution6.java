package kt1;

public class Solution6 {
    public String minWindow(String source, String target) {
        if (source == null || target == null || source.length() < target.length()) {
            return "";
        }

        int[] need = new int[128];
        for (char c : target.toCharArray()) {
            need[c]++;
        }

        int missing = target.length();
        int left = 0;
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;

        for (int right = 0; right < source.length(); right++) {
            char rightChar = source.charAt(right);
            if (need[rightChar] > 0) {
                missing--;
            }
            need[rightChar]--;

            while (missing == 0) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }

                char leftChar = source.charAt(left);
                need[leftChar]++;
                if (need[leftChar] > 0) {
                    missing++;
                }
                left++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : source.substring(bestStart, bestStart + bestLen);
    }
}

