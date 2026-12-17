package kt7;

import java.io.*;
import java.util.*;

public class Solution1 {
    static class State implements Comparable<State> {
        int u;
        long dist;

        State(int u, long dist) {
            this.u = u;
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
        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        dist[s] = 0;

        PriorityQueue<State> pq = new PriorityQueue<>();
        pq.offer(new State(s, 0));

        while (!pq.isEmpty()) {
            State cur = pq.poll();
            int u = cur.u;
            if (cur.dist > dist[u]) continue;

            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                long nd = dist[u] + weight[e];
                if (nd < dist[v]) {
                    dist[v] = nd;
                    pq.offer(new State(v, nd));
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i > 1) sb.append(' ');
            sb.append(dist[i] == INF ? "INF" : dist[i]);
        }
        System.out.println(sb);
    }
}

