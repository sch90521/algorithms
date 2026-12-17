package kt6;

import java.io.*;
import java.util.*;

public class Solution3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int[] to = new int[m];
        int[] next = new int[m];
        int[] inDegree = new int[n + 1];

        for (int i = 0; i < m; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            to[i] = b;
            next[i] = head[a];
            head[a] = i;
            inDegree[b]++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 1; i <= n; i++) {
            if (inDegree[i] == 0) {
                pq.offer(i);
            }
        }

        int[] order = new int[n];
        int idx = 0;

        while (!pq.isEmpty()) {
            int u = pq.poll();
            order[idx++] = u;

            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    pq.offer(v);
                }
            }
        }

        if (idx < n) {
            System.out.println(-1);
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (i > 0) sb.append(' ');
                sb.append(order[i]);
            }
            System.out.println(sb);
        }
    }
}

