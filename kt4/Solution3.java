package kt4;

import java.io.*;
import java.util.*;

public class Solution3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.isEmpty()) return;

        int n = Integer.parseInt(line.trim());
        PriorityQueue<Long> low = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Long> high = new PriorityQueue<>();

        StringTokenizer st = new StringTokenizer("");
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            long num = Long.parseLong(st.nextToken());

            low.offer(num);
            high.offer(low.poll());
            if (low.size() < high.size()) {
                low.offer(high.poll());
            }

            if (i > 0) sb.append(' ');
            if (low.size() > high.size()) {
                sb.append(String.format(Locale.US, "%.1f", (double) low.peek()));
            } else {
                double median = (low.peek() + high.peek()) / 2.0;
                sb.append(String.format(Locale.US, "%.1f", median));
            }
        }

        System.out.println(sb);
    }
}

