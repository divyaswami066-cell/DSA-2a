
import java.util.Scanner;

class M22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] a = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        k = k % n;
        int[] b = new int[n];

        for (int i = 0; i < n; i++) {
            b[(i + k) % n] = a[i];
        }

        System.out.println("Array after right rotation:");
        for (int i = 0; i < n; i++) {
            System.out.print(b[i] + " ");
        }

        sc.close();
    }
}
