import java.util.Arrays;

class M52a {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        long[] ans = new long[a.length];
        long prefix = 1;

        for (int i = 0; i < a.length; i++) {
            ans[i] = prefix;
            prefix *= a[i];
        }

        long suffix = 1;

        for (int i = a.length - 1; i >= 0; i--) {
            ans[i] *= suffix;
            suffix *= a[i];
        }

        System.out.println(Arrays.toString(ans));
    }
}