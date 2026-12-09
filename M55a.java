class M55a {
    public static void main(String[] args) {
        int[] a = {4, 2, 0, 3, 2, 5};

        int left = 0, right = a.length - 1;
        int leftMax = 0, rightMax = 0;
        int water = 0;

        while (left < right) {
            if (a[left] < a[right]) {
                if (a[left] >= leftMax) {
                    leftMax = a[left];
                } else {
                    water += leftMax - a[left];
                }
                left++;
            } else {
                if (a[right] >= rightMax) {
                    rightMax = a[right];
                } else {
                    water += rightMax - a[right];
                }
                right--;
            }
        }

        System.out.println("Trapped Water: " + water + " Units");
    }
}