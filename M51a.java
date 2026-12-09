import java.util.*;

class M51a {
    public static void main(String[] args) {
        int[] a = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;
        int n = a.length;
        int[] ans = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            if (i >= k - 1) {
                ans[i - k + 1] = a[dq.peekFirst()];
            }
        }

        System.out.println(Arrays.toString(ans));
    }
}