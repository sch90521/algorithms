package kt2;

import java.io.*;
import java.util.*;

public class Solution4 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int days = Integer.parseInt(st.nextToken());

        long[] weights = new long[n];
        long left = 0;
        long right = 0;

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            weights[i] = Long.parseLong(st.nextToken());
            left = Math.max(left, weights[i]);
            right += weights[i];
        }

        while (left < right) {
            long mid = left + (right - left) / 2;
            if (canShip(weights, days, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(left);
    }

    private static boolean canShip(long[] weights, int days, long capacity) {
        int neededDays = 1;
        long currentLoad = 0;
        for (long w : weights) {
            if (currentLoad + w > capacity) {
                neededDays++;
                currentLoad = w;
                if (neededDays > days) return false;
            } else {
                currentLoad += w;
            }
        }
        return true;
    }
}

