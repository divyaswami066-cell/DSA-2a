import java.util.Arrays;

class M54 {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 50};
        int[] b = {15, 25, 35, 40};

        int[] c = new int[a.length + b.length];

        for (int i = 0; i < a.length; i++) {
            c[i] = a[i];
        }

        for (int i = 0; i < b.length; i++) {
            c[a.length + i] = b[i];
        }

        Arrays.sort(c);
        System.out.println(Arrays.toString(c));
    }
}