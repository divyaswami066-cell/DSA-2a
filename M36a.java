class M36a {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 5, 6, 7};
        int n = 7;

        long expected = (long) n * (n + 1) / 2;
        long actual = 0;

        for (int x : a) {
            actual += x;
        }

        System.out.println("Missing ID: " + (expected - actual));
    }
}/*   nput array memory = \(4(N-1) = 4 \times 9{,}999 = 39{,}996\) */