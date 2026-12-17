package kt5;

import java.io.*;
import java.util.*;

public class Solution4 {
    static int n;
    static int allMask;
    static int[] banned;
    static int ways = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        allMask = (1 << n) - 1;
        banned = new int[n];

        for (int i = 0; i < b; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken()) - 1;
            int c = Integer.parseInt(st.nextToken()) - 1;
            banned[r] |= (1 << c);
        }

        solve(0, 0, 0, 0);
        System.out.println(ways);
    }

    static void solve(int row, int cols, int diag1, int diag2) {
        if (row == n) {
            ways++;
            return;
        }

        int available = allMask & ~(cols | diag1 | diag2 | banned[row]);
        while (available != 0) {
            int bit = available & -available;
            available ^= bit;
            solve(row + 1, cols | bit, (diag1 | bit) << 1, (diag2 | bit) >> 1);
        }
    }
}

