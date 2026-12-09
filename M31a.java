
import java.util.HashSet;

class M31a{
    public static void main(String[] args) {
        int[] a = {101, 205, 301, 205, 405, 101, 501};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        System.out.print("Duplicate IDs: ");

        for (int x : a) {
            if (seen.contains(x)) {
                if (duplicates.add(x)) {
                    System.out.print(x + " ");
                }
            } else {
                seen.add(x);
            }
        }
    }
}

//Input array memory: 10,000 × 4 = 40,000 bytes (