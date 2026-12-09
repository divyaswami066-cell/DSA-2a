class M33a{
    public static void main(String[] args) {
        int[] a = {45000, 65000, 35000, 90000, 65000, 80000};

        int highest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int x : a) {
            if (x > highest) {
                second = highest;
                highest = x;
            } else if (x < highest && x > second) {
                second = x;
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second highest salary does not exist");
        } else {
            System.out.println("Second Highest Salary: " + second);
        }
    }
}