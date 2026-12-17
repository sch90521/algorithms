package kt5;

import java.io.*;
import java.util.*;

public class Solution3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.isEmpty()) return;

        int n = Integer.parseInt(line.trim());
        int[] a = new int[n];
        StringTokenizer st = new StringTokenizer("");

        int xorAll = 0;
        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            a[i] = Integer.parseInt(st.nextToken());
            xorAll ^= a[i];
        }

        int diffBit = xorAll & -xorAll;
        int num1 = 0, num2 = 0;

        for (int val : a) {
            if ((val & diffBit) == 0) {
                num1 ^= val;
            } else {
                num2 ^= val;
            }
        }

        if (num1 > num2) {
            int temp = num1;
            num1 = num2;
            num2 = temp;
        }

        System.out.println(num1 + " " + num2);
    }
}

