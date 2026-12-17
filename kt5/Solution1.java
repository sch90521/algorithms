package kt5;

import java.io.*;

public class Solution1 {
    static int n;
    static char[] current;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.isEmpty()) return;

        n = Integer.parseInt(line.trim());
        current = new char[2 * n];
        generate(0, 0, 0);
        System.out.print(sb);
    }

    static void generate(int pos, int open, int close) {
        if (pos == 2 * n) {
            sb.append(current).append('\n');
            return;
        }
        if (open < n) {
            current[pos] = '(';
            generate(pos + 1, open + 1, close);
        }
        if (close < open) {
            current[pos] = ')';
            generate(pos + 1, open, close + 1);
        }
    }
}

