import java.util.Scanner;

public class Pattern11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        printPattern(n);
    }

    public static void printPattern(int n) {

        if (n % 2 == 0) {
            System.out.println("Pattern not possible for even rows");
            return;
        }

        int mid = n / 2 + 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == 1 || j == 1 || i == n || j == n ||
                    i == j || i + j == n + 1 ||
                    i == mid || j == mid) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        for (int i = 1; i <= n; i++) {
            System.out.println("* *");
        }
    }
}
