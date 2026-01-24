import java.util.Scanner;
public class Pattern22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of row: ");
        int n = sc.nextInt();
        Pattern22 p1 = new Pattern22();
        p1.printPattern(n);
    }
    public void printPattern(int n){
        for(int i=1; i<=n; i++){
            int num=i;
            for(int j=1; j<=i; j++){
                System.out.print(num-- + " ");
            }
            System.out.println();
        }
    }
}
