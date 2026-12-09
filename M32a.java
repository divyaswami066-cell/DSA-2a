import java.util.HashSet;

class M32a {
    public static void main(String[] args) {
        int[] a = {10, 20, 35, 40, 50, 60};
        int target = 90;

        HashSet<Integer> set = new HashSet<>();

        for (int x : a) {
            int need = target - x;

            if (set.contains(need)) {
                System.out.println(need + " + " + x + " = " + target);
                return;
            }

            set.add(x);
        }
    }
}
//Input array memory = \(10{,}000 \times 4 = 40{,}000\) bytes