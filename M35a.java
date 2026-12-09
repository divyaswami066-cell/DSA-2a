class M35a{
    public static void main(String[] args) {
        int[] a = {-5, 2, 3, -1, 4, -8, 6};
        int current = a[0], max = a[0];
        int start = 0, end = 0, temp = 0;

        for (int i = 1; i < a.length; i++) {
            if (a[i] > current + a[i]) {
                current = a[i];
                temp = i;
            } else {
                current += a[i];
            }

            if (current > max) {
                max = current;
                start = temp;
                end = i;
            }
        }

        System.out.println("Maximum Profit: " + max);
        System.out.print("Subarray: [");
        for (int i = start; i <= end; i++) {
            System.out.print(a[i]);
            if (i < end) System.out.print(", ");
        }
        System.out.println("]");
    }
}/*    Input array memory = \(10{,}000 \times 4 = 40{,}000\) bytes       */