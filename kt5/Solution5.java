package kt5;

import java.io.*;
import java.util.*;

public class Solution5 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.isEmpty()) return;

        int q = Integer.parseInt(line.trim());
        int maxNodes = 1_000_005;
        int[][] next = new int[maxNodes][26];
        int[] subCount = new int[maxNodes];
        int[] endCount = new int[maxNodes];
        int nodesCount = 1;

        StringBuilder out = new StringBuilder();
        StringBuilder wordBuf = new StringBuilder();

        for (int i = 0; i < q; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String op = st.nextToken();

            if (op.equals("ADD")) {
                String word = st.nextToken();
                int curr = 0;
                subCount[curr]++;
                for (int j = 0; j < word.length(); j++) {
                    int c = word.charAt(j) - 'a';
                    if (next[curr][c] == 0) {
                        next[curr][c] = nodesCount++;
                    }
                    curr = next[curr][c];
                    subCount[curr]++;
                }
                endCount[curr]++;
            } else if (op.equals("REMOVE")) {
                String word = st.nextToken();
                int curr = 0;
                subCount[curr]--;
                for (int j = 0; j < word.length(); j++) {
                    int c = word.charAt(j) - 'a';
                    curr = next[curr][c];
                    subCount[curr]--;
                }
                endCount[curr]--;
            } else {
                String prefix = st.nextToken();
                int k = Integer.parseInt(st.nextToken());

                int curr = 0;
                boolean found = true;
                for (int j = 0; j < prefix.length(); j++) {
                    int c = prefix.charAt(j) - 'a';
                    if (next[curr][c] == 0) {
                        found = false;
                        break;
                    }
                    curr = next[curr][c];
                }

                if (!found || subCount[curr] < k) {
                    out.append("NONE\n");
                    continue;
                }

                wordBuf.setLength(0);
                wordBuf.append(prefix);

                while (k > 0) {
                    if (endCount[curr] >= k) {
                        break;
                    }
                    k -= endCount[curr];

                    for (int c = 0; c < 26; c++) {
                        int child = next[curr][c];
                        if (child != 0 && subCount[child] > 0) {
                            if (subCount[child] >= k) {
                                wordBuf.append((char) ('a' + c));
                                curr = child;
                                break;
                            } else {
                                k -= subCount[child];
                            }
                        }
                    }
                }
                out.append(wordBuf).append('\n');
            }
        }

        System.out.print(out);
    }
}

