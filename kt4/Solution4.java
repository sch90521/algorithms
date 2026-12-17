package kt4;

import java.io.*;
import java.util.*;

public class Solution4 {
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

        int[] order = new int[n];
        int head = 0, tail = 0;
        order[tail++] = 0;
        while (head < tail) {
            int u = order[head++];
            if (left[u] != -1) order[tail++] = left[u];
            if (right[u] != -1) order[tail++] = right[u];
        }

        long[] maxDown = new long[n];
        long maxPath = Long.MIN_VALUE;

        for (int i = n - 1; i >= 0; i--) {
            int u = order[i];
            long lGain = (left[u] != -1 && maxDown[left[u]] > 0) ? maxDown[left[u]] : 0;
            long rGain = (right[u] != -1 && maxDown[right[u]] > 0) ? maxDown[right[u]] : 0;

            maxPath = Math.max(maxPath, val[u] + lGain + rGain);
            maxDown[u] = val[u] + Math.max(lGain, rGain);
        }

        System.out.println(maxPath);
    }
}

