package kt4;

import java.io.*;
import java.util.*;

public class Solution2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        Map<Integer, Integer> freq = new HashMap<>(n);
        int read = 0;
        while (read < n) {
            if (!st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            int num = Integer.parseInt(st.nextToken());
            freq.put(num, freq.getOrDefault(num, 0) + 1);
            read++;
        }

        List<Integer> unique = new ArrayList<>(freq.keySet());
        unique.sort((a, b) -> {
            int fa = freq.get(a);
            int fb = freq.get(b);
            if (fa != fb) return Integer.compare(fb, fa);
            return Integer.compare(a, b);
        });

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < k; i++) {
            if (i > 0) sb.append(' ');
            sb.append(unique.get(i));
        }
        System.out.println(sb);
    }
}

