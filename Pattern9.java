
import java.util.Scanner;

public class Pattern9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        printPattern(n);
    }
    public static void printPattern(int n){
        if(n%2==0){
            System.out.println("Pattern is not possible for even Rows!!");
            return;
        }
        int mid= n/2 + 1;
        for(int i=1;i<=n; i++){
            for(int j=1; j<=n; j++){
                if(i==mid || j==mid)
                System.out.print("* ");
                else
                    System.out.print("  "); //double space should be given otherwise it occupies the space of *.
            }
            System.out.println();
        }
    }
}

