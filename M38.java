class M38{
    public static void main(String[] args) {
        int[] a = {7, 2, 5, 1, 8, 3, 9};
        int max = 0, buy = 0, sell = 0;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] - a[i] > max) {
                    max = a[j] - a[i];
                    buy = a[i];
                    sell = a[j];
                }
            }
        }

        System.out.println("Maximum Profit: " + max);
        System.out.println("Buy Price: " + buy);
        System.out.println("Sell Price: " + sell);
    }
}