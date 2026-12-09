
class M31 {
    public static void main(String[] args) {
        int[] a = {101, 205, 301, 205, 405, 101, 501};
        boolean[] printed = new boolean[a.length];

        System.out.print("Duplicate IDs: ");

        for (int i = 0; i < a.length; i++) {
            if (printed[i]) {
                continue;
            }

            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    System.out.print(a[i] + " ");
                    printed[i] = true;
                    break;
                }
            }
        }
    }
}
