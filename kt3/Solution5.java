package kt3;

import java.io.*;
import java.util.*;

public class Solution5 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        char[][] grid = new char[n][m];
        int startR = -1, startC = -1;

        for (int i = 0; i < n; i++) {
            String row = br.readLine();
            for (int j = 0; j < m; j++) {
                grid[i][j] = row.charAt(j);
                if (grid[i][j] == 'S') {
                    startR = i;
                    startC = j;
                }
            }
        }

        int maxStates = n * m * 1024;
        boolean[][][] visited = new boolean[n][m][1024];
        int[] qR = new int[maxStates];
        int[] qC = new int[maxStates];
        int[] qMask = new int[maxStates];
        int[] qDist = new int[maxStates];

        int head = 0, tail = 0;
        visited[startR][startC][0] = true;
        qR[tail] = startR;
        qC[tail] = startC;
        qMask[tail] = 0;
        qDist[tail] = 0;
        tail++;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (head < tail) {
            int r = qR[head];
            int c = qC[head];
            int mask = qMask[head];
            int dist = qDist[head];
            head++;

            if (grid[r][c] == 'T') {
                System.out.println(dist);
                return;
            }

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;

                char cell = grid[nr][nc];
                if (cell == '#') continue;

                int nextMask = mask;
                if (cell >= 'A' && cell <= 'J') {
                    int keyBit = 1 << (cell - 'A');
                    if ((mask & keyBit) == 0) continue;
                } else if (cell >= 'a' && cell <= 'j') {
                    nextMask |= (1 << (cell - 'a'));
                }

                if (!visited[nr][nc][nextMask]) {
                    visited[nr][nc][nextMask] = true;
                    qR[tail] = nr;
                    qC[tail] = nc;
                    qMask[tail] = nextMask;
                    qDist[tail] = dist + 1;
                    tail++;
                }
            }
        }

        System.out.println(-1);
    }
}

