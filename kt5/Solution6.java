package kt5;

import java.io.*;
import java.util.*;

public class Solution6 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.isEmpty()) return;

        int n = Integer.parseInt(line.trim());
        int maxNodes = (n + 2) * 30;
        int[] zero = new int[maxNodes];
        int[] one = new int[maxNodes];
        int nodesCount = 1;

        int curr = 0;
        for (int bit = 29; bit >= 0; bit--) {
            if (zero[curr] == 0) zero[curr] = nodesCount++;
            curr = zero[curr];
        }

        StringTokenizer st = new StringTokenizer("");
        int prefXor = 0;
        int maxXor = 0;

        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int val = Integer.parseInt(st.nextToken());
            prefXor ^= val;

            int searchNode = 0;
            int currentBest = 0;
            for (int bit = 29; bit >= 0; bit--) {
                int b = (prefXor >> bit) & 1;
                if (b == 0) {
                    if (one[searchNode] != 0) {
                        currentBest |= (1 << bit);
                        searchNode = one[searchNode];
                    } else {
                        searchNode = zero[searchNode];
                    }
                } else {
                    if (zero[searchNode] != 0) {
                        currentBest |= (1 << bit);
                        searchNode = zero[searchNode];
                    } else {
                        searchNode = one[searchNode];
                    }
                }
            }
            if (currentBest > maxXor) {
                maxXor = currentBest;
            }

            int insertNode = 0;
            for (int bit = 29; bit >= 0; bit--) {
                int b = (prefXor >> bit) & 1;
                if (b == 0) {
                    if (zero[insertNode] == 0) zero[insertNode] = nodesCount++;
                    insertNode = zero[insertNode];
                } else {
                    if (one[insertNode] == 0) one[insertNode] = nodesCount++;
                    insertNode = one[insertNode];
                }
            }
        }

        System.out.println(maxXor);
    }
}

