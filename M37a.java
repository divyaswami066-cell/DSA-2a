class M37a {
    public static void main(String[] args) {
        int[] a = {2, 2, 1, 2, 3, 2, 2};
        int candidate = 0, count = 0;

        for (int x : a) {
            if (count == 0) {
                candidate = x;
            }

            if (x == candidate) {
                count++;
            } else {
                count--;
            }
        }

        count = 0;
        for (int x : a) {
            if (x == candidate) {
                count++;
            }
        }

        if (count > a.length / 2) {
            System.out.println("Majority Candidate: " + candidate);
        } else {
            System.out.println("No majority candidate");
        }
    }
}