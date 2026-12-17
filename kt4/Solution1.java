package kt4;

import java.io.*;
import java.util.*;

public class Solution1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.isEmpty()) return;

        int n = Integer.parseInt(line.trim());
        long[] val = new long[n];
        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            val[i] = Long.parseLong(st.nextToken());
            left[i] = Integer.parseInt(st.nextToken());
            right[i] = Integer.parseInt(st.nextToken());
        }

        int[] queue = new int[n];
        int head = 0, tail = 0;
        queue[tail++] = 0;

        StringBuilder sb = new StringBuilder();
        boolean firstLevel = true;

        while (head < tail) {
            int levelEnd = tail;
            long levelSum = 0;

            while (head < levelEnd) {
                int u = queue[head++];
                levelSum += val[u];
                if (left[u] != -1) queue[tail++] = left[u];
                if (right[u] != -1) queue[tail++] = right[u];
            }

            if (!firstLevel) sb.append(' ');
            sb.append(levelSum);
            firstLevel = false;
        }

        System.out.println(sb);
    }
}

