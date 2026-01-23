import java.util.Scanner;

public class Pattern16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of row: ");
        int n = sc.nextInt();
        Pattern16 p1 = new Pattern16();
        p1.printPattern(n);
    }
    public void printPattern(int n){
        int space= n; int patternWidth=1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=patternWidth; j++){
                System.out.print("* ");
            }
            space++;
            patternWidth--;
            System.out.println();
        }
    }
}
