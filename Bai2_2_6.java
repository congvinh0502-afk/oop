import java.util.Scanner;

public class Bai2_2_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Phuong trinh bac 1");
        System.out.println("2. Phuong trinh bac 2");
        int choice = sc.nextInt();

        if (choice == 1) {
            double a = sc.nextDouble();
            double b = sc.nextDouble();

            if (a == 0) {
                if (b == 0) System.out.println("Vo so nghiem");
                else System.out.println("Vo nghiem");
            } else {
                System.out.println("x = " + (-b / a));
            }
        }

        if (choice == 2) {
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();

            double delta = b * b - 4 * a * c;

            if (delta > 0) {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.println("x1 = " + x1 + ", x2 = " + x2);
            } else if (delta == 0) {
                System.out.println("x = " + (-b / (2 * a)));
            } else {
                System.out.println("Vo nghiem");
            }
        }
    }
}