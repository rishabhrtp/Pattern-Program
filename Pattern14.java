import java.util.Scanner;

public class Pattern14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of Rows");
        int n = sc.nextInt();
        Pattern14 p1 = new Pattern14();
        p1.printPattern(n);
    }
    public void printPattern(int n){
        int num = n;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=num; j++){
                System.out.print("* ");
            }
            num--;
            System.out.println();
        }
    }
    }

