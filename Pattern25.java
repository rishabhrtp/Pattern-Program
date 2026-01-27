import java.util.Scanner;
public class Pattern25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of row: ");
        int n = sc.nextInt();
        Pattern25 p1 = new Pattern25();
        p1.printPattern(n);
    }
    public void printPattern(int n){
        int num=1;
        // int temp = num;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(num-- +"\t");
            }
            num=num+2*i+1;
            System.out.println();
        }
    }
}
