
import java.util.Scanner;

class M23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        int index = 0;

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            if (a[i] % 2 == 0) {
                b[index] = a[i];
                index++;
            }
        }

        for (int i = 0; i < n; i++) {
            if (a[i] % 2 != 0) {
                b[index] = a[i];
                index++;
            }
        }

        System.out.println("Array after separating even and odd:");
        for (int i = 0; i < n; i++) {
            System.out.print(b[i] + " ");
        }

        sc.close();
    }
}
