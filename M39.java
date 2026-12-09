class M39 {
    public static void main(String[] args) {
        int[] a = {100, 4, 200, 1, 3, 2, 5};
        int max = 0, start = 0;

        for (int x : a) {
            int count = 1;
            int next = x + 1;

            while (true) {
                boolean found = false;

                for (int y : a) {
                    if (y == next) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    break;
                }

                count++;
                next++;
            }

            if (count > max) {
                max = count;
                start = x;
            }
        }

        System.out.print("Longest Consecutive Sequence: ");
        for (int i = start; i < start + max; i++) {
            System.out.print(i);
            if (i < start + max - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println("Length: " + max);
    }
}