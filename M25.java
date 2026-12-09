public class M25 {
    public static void main(String[] args) {

        int[] arr = {7, 1, 5, 3, 6, 4};

        int maxDiff = -1;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j] > arr[i]) {

                    int diff = arr[j] - arr[i];

                    if (diff > maxDiff) {
                        maxDiff = diff;
                    }
                }
            }
        }

        System.out.println("Maximum Difference: " + maxDiff);
    }
}