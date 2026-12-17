package kt6;

import java.io.*;
import java.util.*;

public class Solution5 {
    static int[] parent;
    static int[] parity;
    static int[] size;

    static int find(int v) {
        if (parent[v] == v) {
            return v;
        }
        int root = find(parent[v]);
        parity[v] ^= parity[parent[v]];
        parent[v] = root;
        return root;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        parent = new int[n + 1];
        parity = new int[n + 1];
        size = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean possible = true;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < q; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());

            if (!possible) {
                sb.append("NO\n");
                continue;
            }

            int rootU = find(u);
            int rootV = find(v);

            if (rootU == rootV) {
                if ((parity[u] ^ parity[v]) != r) {
                    possible = false;
                    sb.append("NO\n");
                } else {
                    sb.append("YES\n");
                }
            } else {
                if (size[rootU] < size[rootV]) {
                    int tempNode = rootU;
                    rootU = rootV;
                    rootV = tempNode;

                    int tempOrig = u;
                    u = v;
                    v = tempOrig;
                }
                parent[rootV] = rootU;
                parity[rootV] = parity[u] ^ parity[v] ^ r;
                size[rootU] += size[rootV];
                sb.append("YES\n");
            }
        }

        System.out.print(sb);
    }
}

