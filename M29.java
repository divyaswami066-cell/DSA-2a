
import java.util.Scanner;

class M29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int maxSum = Integer.MIN_VALUE;
        int row = 0;

        for (int i = 0; i < r; i++) {
            int sum = 0;

            for (int j = 0; j < c; j++) {
                sum = sum + a[i][j];
            }

            if (sum > maxSum) {
                maxSum = sum;
                row = i;
            }
        }

        System.out.println("Row with maximum sum: " + (row + 1));
        System.out.println("Maximum sum: " + maxSum);

        sc.close();
    }
}
