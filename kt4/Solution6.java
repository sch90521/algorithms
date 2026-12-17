package kt4;

import java.io.*;
import java.util.*;

public class Solution6 {
    static PriorityQueue<Long> low = new PriorityQueue<>(Collections.reverseOrder());
    static PriorityQueue<Long> high = new PriorityQueue<>();
    static Map<Long, Integer> delayed = new HashMap<>();
    static int lowSize = 0, highSize = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            a[i] = Long.parseLong(st.nextToken());
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            addNum(a[i]);
            if (i >= k) {
                removeNum(a[i - k]);
            }
            if (i >= k - 1) {
                if (i > k - 1) sb.append(' ');
                sb.append(String.format(Locale.US, "%.1f", getMedian(k)));
            }
        }

        System.out.println(sb);
    }

    static void addNum(long num) {
        if (low.isEmpty() || num <= low.peek()) {
            low.offer(num);
            lowSize++;
        } else {
            high.offer(num);
            highSize++;
        }
        rebalance();
    }

    static void removeNum(long num) {
        delayed.put(num, delayed.getOrDefault(num, 0) + 1);
        if (num <= low.peek()) {
            lowSize--;
            if (num == low.peek()) prune(low);
        } else {
            highSize--;
            if (!high.isEmpty() && num == high.peek()) prune(high);
        }
        rebalance();
    }

    static void rebalance() {
        if (lowSize > highSize + 1) {
            high.offer(low.poll());
            lowSize--;
            highSize++;
            prune(low);
        } else if (lowSize < highSize) {
            low.offer(high.poll());
            lowSize++;
            highSize--;
            prune(high);
        }
    }

    static void prune(PriorityQueue<Long> heap) {
        while (!heap.isEmpty()) {
            long top = heap.peek();
            Integer cnt = delayed.get(top);
            if (cnt != null && cnt > 0) {
                if (cnt == 1) delayed.remove(top);
                else delayed.put(top, cnt - 1);
                heap.poll();
            } else {
                break;
            }
        }
    }

    static double getMedian(int k) {
        if ((k & 1) == 1) {
            return (double) low.peek();
        }
        return (low.peek() + high.peek()) / 2.0;
    }
}

