package kt2;

import java.io.*;
import java.util.*;

public class Solution5 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());

        Map<Long, Integer> prefixCounts = new HashMap<>();
        prefixCounts.put(0L, 1);

        long currentSum = 0;
        long count = 0;

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            currentSum += Long.parseLong(st.nextToken());
            count += prefixCounts.getOrDefault(currentSum - k, 0);
            prefixCounts.put(currentSum, prefixCounts.getOrDefault(currentSum, 0) + 1);
        }

        System.out.println(count);
    }
}

