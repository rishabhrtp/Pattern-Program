import java.util.Scanner;

public class Pattern16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of rows: ");
        int n = sc.nextInt();
        Pattern16 p1 = new Pattern16();
        p1.printPattern(n);
    }

    public static void printPattern(int n) {
        int space = 0;
        int patternWidth = n;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= space; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= patternWidth; j++) {
                System.out.print("* ");
            }

            space++;
            patternWidth--;
            System.out.println();
        }
    }
}
