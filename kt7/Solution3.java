package kt7;

import java.io.*;
import java.util.*;

public class Solution3 {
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
        int k = Integer.parseInt(st.nextToken());

        long INF = Long.MAX_VALUE / 4;
        long[] dist = new long[n + 1];
        int[] nearest = new int[n + 1];
        Arrays.fill(dist, INF);
        Arrays.fill(nearest, -1);

        PriorityQueue<State> pq = new PriorityQueue<>();
        for (int i = 0; i < k; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int p = Integer.parseInt(st.nextToken());
            dist[p] = 0;
            nearest[p] = p;
            pq.offer(new State(p, 0));
        }

        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int[] to = new int[2 * m];
        long[] weight = new long[2 * m];
        int[] next = new int[2 * m];
        int edgeIdx = 0;

        for (int i = 0; i < m; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            long w = Long.parseLong(st.nextToken());

            to[edgeIdx] = v;
            weight[edgeIdx] = w;
            next[edgeIdx] = head[u];
            head[u] = edgeIdx++;

            to[edgeIdx] = u;
            weight[edgeIdx] = w;
            next[edgeIdx] = head[v];
            head[v] = edgeIdx++;
        }

        while (!pq.isEmpty()) {
            State cur = pq.poll();
            int u = cur.u;
            if (cur.dist > dist[u]) continue;

            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                long nd = dist[u] + weight[e];
                if (nd < dist[v]) {
                    dist[v] = nd;
                    nearest[v] = nearest[u];
                    pq.offer(new State(v, nd));
                } else if (nd == dist[v] && nearest[u] < nearest[v]) {
                    nearest[v] = nearest[u];
                    pq.offer(new State(v, nd));
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (dist[i] == INF) {
                sb.append("-1 -1\n");
            } else {
                sb.append(nearest[i]).append(' ').append(dist[i]).append('\n');
            }
        }
        System.out.print(sb);
    }
}

