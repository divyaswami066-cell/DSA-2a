import java.util.Arrays;

class M40a {
    static void reverse(int[] a, int left, int right) {
        while (left < right) {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int k = 2;
        k = k % a.length;

        reverse(a, 0, a.length - 1);
        reverse(a, 0, k - 1);
        reverse(a, k, a.length - 1);

        System.out.println(Arrays.toString(a));
    }
}