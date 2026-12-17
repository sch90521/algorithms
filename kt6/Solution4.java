package kt6;

import java.io.*;
import java.util.*;

public class Solution4 {
    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        Node dummy = new Node(0);
        Node tail = dummy;

        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            tail.next = new Node(Integer.parseInt(st.nextToken()));
            tail = tail.next;
        }

        if (k > 1) {
            Node groupPrev = dummy;
            while (true) {
                Node kth = groupPrev;
                for (int i = 0; i < k && kth != null; i++) {
                    kth = kth.next;
                }
                if (kth == null) {
                    break;
                }

                Node groupNext = kth.next;
                Node prev = groupNext;
                Node curr = groupPrev.next;

                while (curr != groupNext) {
                    Node tmp = curr.next;
                    curr.next = prev;
                    prev = curr;
                    curr = tmp;
                }

                Node oldGroupHead = groupPrev.next;
                groupPrev.next = kth;
                groupPrev = oldGroupHead;
            }
        }

        StringBuilder sb = new StringBuilder();
        Node curr = dummy.next;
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

