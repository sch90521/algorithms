package kt7;

import java.io.*;
import java.util.*;

public class Solution5 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.isEmpty()) return;

        StringTokenizer st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());

        int[] uEdge = new int[m];
        int[] vEdge = new int[m];
        long[] wEdge = new long[m];

        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int[] to = new int[m];
        int[] next = new int[m];

        for (int i = 0; i < m; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            long w = Long.parseLong(st.nextToken());

            uEdge[i] = u;
            vEdge[i] = v;
            wEdge[i] = w;

            to[i] = v;
            next[i] = head[u];
            head[u] = i;
        }

        long INF = Long.MAX_VALUE / 4;
        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        dist[s] = 0;

        for (int iter = 0; iter < n - 1; iter++) {
            boolean updated = false;
            for (int i = 0; i < m; i++) {
                int u = uEdge[i];
                int v = vEdge[i];
                if (dist[u] != INF && dist[u] + wEdge[i] < dist[v]) {
                    dist[v] = dist[u] + wEdge[i];
                    updated = true;
                }
            }
            if (!updated) break;
        }

        boolean[] negCycle = new boolean[n + 1];
        int[] queue = new int[n + 1];
        int qHead = 0, qTail = 0;

        for (int i = 0; i < m; i++) {
            int u = uEdge[i];
            int v = vEdge[i];
            if (dist[u] != INF && dist[u] + wEdge[i] < dist[v]) {
                if (!negCycle[v]) {
                    negCycle[v] = true;
                    queue[qTail++] = v;
                }
            }
        }

        while (qHead < qTail) {
            int u = queue[qHead++];
            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                if (!negCycle[v]) {
                    negCycle[v] = true;
                    queue[qTail++] = v;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (dist[i] == INF) {
                sb.append("*\n");
            } else if (negCycle[i]) {
                sb.append("-\n");
            } else {
                sb.append(dist[i]).append('\n');
            }
        }
        System.out.print(sb);
    }
}

