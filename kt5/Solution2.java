package kt5;

import java.io.*;
import java.util.*;

public class Solution2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.isEmpty()) return;

        int q = Integer.parseInt(line.trim());
        int maxNodes = 1_000_005;
        int[][] next = new int[maxNodes][26];
        int[] passCount = new int[maxNodes];
        int nodesCount = 1;

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < q; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String op = st.nextToken();
            String word = st.nextToken();

            if (op.equals("ADD")) {
                int curr = 0;
                for (int j = 0; j < word.length(); j++) {
                    int c = word.charAt(j) - 'a';
                    if (next[curr][c] == 0) {
                        next[curr][c] = nodesCount++;
                    }
                    curr = next[curr][c];
                    passCount[curr]++;
                }
            } else if (op.equals("REMOVE")) {
                int curr = 0;
                for (int j = 0; j < word.length(); j++) {
                    int c = word.charAt(j) - 'a';
                    curr = next[curr][c];
                    passCount[curr]--;
                }
            } else {
                int curr = 0;
                boolean found = true;
                for (int j = 0; j < word.length(); j++) {
                    int c = word.charAt(j) - 'a';
                    if (next[curr][c] == 0) {
                        found = false;
                        break;
                    }
                    curr = next[curr][c];
                }
                sb.append(found ? passCount[curr] : 0).append('\n');
            }
        }

        System.out.print(sb);
    }
}

