class M33{
    public static void main(String[] args) {
        int[] a = {45000, 65000, 35000, 90000, 65000, 80000};

        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }

        for (int i = a.length - 2; i >= 0; i--) {
            if (a[i] < a[a.length - 1]) {
                System.out.println("Second Highest Salary: " + a[i]);
                return;
            }
        }
    }
}