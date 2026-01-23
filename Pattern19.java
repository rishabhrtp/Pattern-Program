import java.util.Scanner;
public class Pattern19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of row: ");
        int n = sc.nextInt();
        Pattern19 p1 = new Pattern19();
        p1.printPattern(n);
    }
    public void printPattern(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
