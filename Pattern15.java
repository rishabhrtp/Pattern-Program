import java.util.Scanner;

public class Pattern15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of rows: ");
        int n = sc.nextInt();

        Pattern15 p1 = new Pattern15();
        p1.printPattern(n);
    }

    public void printPattern(int n) {
        int space = n - 1;
        int patternWidth = 1;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= space; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= patternWidth; j++) {
                System.out.print("* ");
            }
            space--;
            patternWidth++;
            System.out.println();
        }
        
    }
}
