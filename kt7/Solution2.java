package kt7;

import java.io.*;
import java.util.*;

public class Solution2 {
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

        for (int i = 0; i < m; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            uEdge[i] = Integer.parseInt(st.nextToken());
            vEdge[i] = Integer.parseInt(st.nextToken());
            wEdge[i] = Long.parseLong(st.nextToken());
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

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i > 1) sb.append(' ');
            sb.append(dist[i] == INF ? "INF" : dist[i]);
        }
        System.out.println(sb);
    }
}

