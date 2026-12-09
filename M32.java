class M32{
    public static void main(String[] args) {
        int[] a = {10, 20, 35, 40, 50, 60};
        int target = 90;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] + a[j] == target) {
                    System.out.println(a[i] + " + " + a[j] + " = " + target);
                    return;
                }
            }
        }
    }
}