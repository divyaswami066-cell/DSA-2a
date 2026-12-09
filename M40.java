import java.util.Arrays;

class M40 {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int k = 2;
        k = k % a.length;

        for (int r = 0; r < k; r++) {
            int last = a[a.length - 1];

            for (int i = a.length - 1; i > 0; i--) {
                a[i] = a[i - 1];
            }

            a[0] = last;
        }

        System.out.println(Arrays.toString(a));
    }
}