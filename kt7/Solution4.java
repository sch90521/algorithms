package kt7;

import java.io.*;
import java.util.*;

public class Solution4 {
    static class State implements Comparable<State> {
        int u;
        int used;
        long dist;

        State(int u, int used, long dist) {
            this.u = u;
            this.used = used;
            this.dist = dist;
        }

        @Override
        public int compareTo(State o) {
            return Long.compare(this.dist, o.dist);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.isEmpty()) return;

        StringTokenizer st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int t = Integer.parseInt(st.nextToken());

        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int[] to = new int[m];
        long[] weight = new long[m];
        int[] next = new int[m];

        for (int i = 0; i < m; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            long w = Long.parseLong(st.nextToken());
            to[i] = v;
            weight[i] = w;
            next[i] = head[u];
            head[u] = i;
        }

        long INF = Long.MAX_VALUE / 4;
        long[][] dist = new long[n + 1][2];
        for (int i = 1; i <= n; i++) {
            dist[i][0] = INF;
            dist[i][1] = INF;
        }
        dist[s][0] = 0;

        PriorityQueue<State> pq = new PriorityQueue<>();
        pq.offer(new State(s, 0, 0));

        while (!pq.isEmpty()) {
            State cur = pq.poll();
            int u = cur.u;
            int used = cur.used;
            if (cur.dist > dist[u][used]) continue;

            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                long w = weight[e];

                if (dist[u][used] + w < dist[v][used]) {
                    dist[v][used] = dist[u][used] + w;
                    pq.offer(new State(v, used, dist[v][used]));
                }

                if (used == 0) {
                    long halfW = w / 2;
                    if (dist[u][0] + halfW < dist[v][1]) {
                        dist[v][1] = dist[u][0] + halfW;
                        pq.offer(new State(v, 1, dist[v][1]));
                    }
                }
            }
        }

        long ans = Math.min(dist[t][0], dist[t][1]);
        System.out.println(ans == INF ? -1 : ans);
    }
}

