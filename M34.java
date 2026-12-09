import java.util.Arrays;

class M34 {
    public static void main(String[] args) {
        int[] a = {0, 15, 0, 25, 40, 0, 10};
        int[] b = new int[a.length];
        int k = 0;

        for (int x : a) {
            if (x != 0) {
                b[k++] = x;
            }
        }

        System.out.println(Arrays.toString(b));
    }
}