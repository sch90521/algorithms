package kt6;

import java.io.*;
import java.util.*;

public class Solution6 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = br.readLine().trim();
        }

        boolean[][] adj = new boolean[k][k];
        int[] inDegree = new int[k];

        for (int i = 0; i < n - 1; i++) {
            String w1 = words[i];
            String w2 = words[i + 1];
            int minLen = Math.min(w1.length(), w2.length());
            boolean foundDiff = false;

            for (int j = 0; j < minLen; j++) {
                char c1 = w1.charAt(j);
                char c2 = w2.charAt(j);
                if (c1 != c2) {
                    int u = c1 - 'a';
                    int v = c2 - 'a';
                    if (!adj[u][v]) {
                        adj[u][v] = true;
                        inDegree[v]++;
                    }
                    foundDiff = true;
                    break;
                }
            }

            if (!foundDiff && w1.length() > w2.length()) {
                System.out.println("IMPOSSIBLE");
                return;
            }
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < k; i++) {
            if (inDegree[i] == 0) {
                pq.offer(i);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            int u = pq.poll();
            sb.append((char) ('a' + u));

            for (int v = 0; v < k; v++) {
                if (adj[u][v]) {
                    inDegree[v]--;
                    if (inDegree[v] == 0) {
                        pq.offer(v);
                    }
                }
            }
        }

        if (sb.length() < k) {
            System.out.println("IMPOSSIBLE");
        } else {
            System.out.println(sb);
        }
    }
}

