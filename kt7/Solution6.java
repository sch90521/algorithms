package kt7;

import java.io.*;
import java.util.*;

public class Solution6 {
    static final int MOD = 1_000_000_007;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.isEmpty()) return;

        StringTokenizer st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int t = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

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
        long[] dpCost = new long[n + 1];
        int[] dpWays = new int[n + 1];
        Arrays.fill(dpCost, INF);

        dpCost[s] = 0;
        dpWays[s] = 1;

        long bestCost = (s == t) ? 0 : INF;
        int totalWays = (s == t) ? 1 : 0;

        for (int step = 1; step <= K; step++) {
            long[] nextCost = new long[n + 1];
            int[] nextWays = new int[n + 1];
            Arrays.fill(nextCost, INF);

            for (int i = 0; i < m; i++) {
                int u = uEdge[i];
                if (dpCost[u] == INF) continue;

                int v = vEdge[i];
                long candCost = dpCost[u] + wEdge[i];

                if (candCost < nextCost[v]) {
                    nextCost[v] = candCost;
                    nextWays[v] = dpWays[u];
                } else if (candCost == nextCost[v]) {
                    nextWays[v] += dpWays[u];
                    if (nextWays[v] >= MOD) nextWays[v] -= MOD;
                }
            }

            dpCost = nextCost;
            dpWays = nextWays;

            if (dpCost[t] != INF) {
                if (dpCost[t] < bestCost) {
                    bestCost = dpCost[t];
                    totalWays = dpWays[t];
                } else if (dpCost[t] == bestCost) {
                    totalWays += dpWays[t];
                    if (totalWays >= MOD) totalWays -= MOD;
                }
            }
        }

        if (bestCost == INF) {
            System.out.println("IMPOSSIBLE");
        } else {
            System.out.println(bestCost + " " + totalWays);
        }
    }
}

