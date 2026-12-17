package kt3;

import java.io.*;
import java.util.*;

public class Solution4 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] heights = new int[m];
        int[] stack = new int[m + 1];
        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            String row = br.readLine();
            for (int j = 0; j < m; j++) {
                if (row.charAt(j) == '1') {
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }

            int top = -1;
            for (int j = 0; j <= m; j++) {
                int h = (j == m) ? 0 : heights[j];
                while (top >= 0 && h < heights[stack[top]]) {
                    int height = heights[stack[top--]];
                    int width = (top < 0) ? j : (j - stack[top] - 1);
                    maxArea = Math.max(maxArea, height * width);
                }
                stack[++top] = j;
            }
        }

        System.out.println(maxArea);
    }
}

