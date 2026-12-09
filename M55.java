class M55 {
    public static void main(String[] args) {
        int[] a = {4, 2, 0, 3, 2, 5};
        int water = 0;

        for (int i = 0; i < a.length; i++) {
            int left = a[i];
            int right = a[i];

            for (int j = 0; j <= i; j++) {
                if (a[j] > left) {
                    left = a[j];
                }
            }

            for (int j = i; j < a.length; j++) {
                if (a[j] > right) {
                    right = a[j];
                }
            }

            water += Math.min(left, right) - a[i];
        }

        System.out.println("Trapped Water: " + water + " Units");
    }
}