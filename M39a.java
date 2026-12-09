import java.util.HashSet;

class M39a {
    public static void main(String[] args) {
        int[] a = {100, 4, 200, 1, 3, 2, 5};
        HashSet<Integer> set = new HashSet<>();

        for (int x : a) {
            set.add(x);
        }

        int max = 0, start = 0;

        for (int x : set) {
            if (!set.contains(x - 1)) {
                int count = 1;
                int next = x + 1;

                while (set.contains(next)) {
                    count++;
                    next++;
                }

                if (count > max) {
                    max = count;
                    start = x;
                }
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