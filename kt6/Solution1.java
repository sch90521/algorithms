package kt6;

import java.io.*;
import java.util.*;

public class Solution1 {
    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.isEmpty()) return;

        int n = Integer.parseInt(line.trim());
        StringTokenizer st = new StringTokenizer("");

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int val = Integer.parseInt(st.nextToken());
            Node newNode = new Node(val);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        Node prev = null;
        Node curr = head;
        while (curr != null) {
            Node nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        head = prev;

        StringBuilder sb = new StringBuilder();
        curr = head;
        boolean first = true;
        while (curr != null) {
            if (!first) sb.append(' ');
            sb.append(curr.val);
            first = false;
            curr = curr.next;
        }
        System.out.println(sb);
    }
}

