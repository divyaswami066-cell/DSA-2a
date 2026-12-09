import java.util.Arrays;

class M51{
    public static void main(String[] args) {
        int[] a = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;
        int[] ans = new int[a.length - k + 1];

        for (int i = 0; i <= a.length - k; i++) {
            int max = a[i];

            for (int j = i; j < i + k; j++) {
                if (a[j] > max) {
                    max = a[j];
                }
            }
            ans[i] = max;
        }

        System.out.println(Arrays.toString(ans));
    }
}