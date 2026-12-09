class M53 {
    public static void main(String[] args) {
        int[] arr = {900, 940, 950, 1100, 1500, 1800};
        int[] dep = {910, 1200, 1120, 1130, 1900, 2000};
        int max = 0;

        for (int i = 0; i < arr.length; i++) {
            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[j] <= arr[i] && dep[j] >= arr[i]) {
                    count++;
                }
            }

            if (count > max) {
                max = count;
            }
        }

        System.out.println("Minimum Platforms Required: " + max);
    }
}