import java.util.Arrays;

class M52 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        long[] ans = new long[a.length];

        for (int i = 0; i < a.length; i++) {
            long product = 1;

            for (int j = 0; j < a.length; j++) {
                if (i != j) {
                    product *= a[j];
                }
            }
            ans[i] = product;
        }

        System.out.println(Arrays.toString(ans));
    }
}