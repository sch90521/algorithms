package kt4;

import java.io.*;
import java.util.*;

public class Solution5 {
    static class Pair implements Comparable<Pair> {
        int i, j;
        long sum;

        Pair(int i, int j, long sum) {
            this.i = i;
            this.j = j;
            this.sum = sum;
        }

        @Override
        public int compareTo(Pair o) {
            return Long.compare(this.sum, o.sum);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        long[] a = new long[n];
        st = new StringTokenizer("");
        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            a[i] = Long.parseLong(st.nextToken());
        }

        long[] b = new long[m];
        for (int j = 0; j < m; j++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            b[j] = Long.parseLong(st.nextToken());
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int limit = Math.min(n, k);
        for (int i = 0; i < limit; i++) {
            pq.offer(new Pair(i, 0, a[i] + b[0]));
        }

        long ans = 0;
        for (int step = 0; step < k; step++) {
            Pair cur = pq.poll();
            ans = cur.sum;
            if (cur.j + 1 < m) {
                pq.offer(new Pair(cur.i, cur.j + 1, a[cur.i] + b[cur.j + 1]));
            }
        }

        System.out.println(ans);
    }
}

