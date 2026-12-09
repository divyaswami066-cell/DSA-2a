import java.util.Arrays;

class M34a {
    public static void main(String[] args) {
        int[] a = {0, 15, 0, 25, 40, 0, 10};
        int k = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                a[k++] = a[i];
            }
        }

        while (k < a.length) {
            a[k++] = 0;
        }

        System.out.println(Arrays.toString(a));
    }
}/*- Input array memory = \(10{,}000 \times 4 = 40{,}000\) bytes (approximately 40 KB).
- Brute force additional array = \(10{,}000 \times 4 = 40{,}000\) bytes (approximately 40 KB).
- Optimized method uses O(1) additional memory.*/