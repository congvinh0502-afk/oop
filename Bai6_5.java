import java.util.*;

public class Bai6_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap n: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        Arrays.sort(arr);

        System.out.println("Mang sau sap xep:");
        for (int x : arr) System.out.print(x + " ");

        System.out.println("\nTong: " + sum);
        System.out.println("Trung binh: " + (double) sum / n);
    }
}