import java.util.Scanner;
public class Pattern26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of row: ");
        int n = sc.nextInt();
        Pattern26 p1 = new Pattern26();
        p1.printPattern(n);
    }
    public void printPattern(int n){
        int num=n*(n+1)/2;
        for(int i=1; i<=n; i++){
            // int temp = num - i + 1;
            for(int j=1; j<=i; j++){
                System.out.print(num++ +"\t");
            }
            num=num-2*i+1;
            System.out.println();
        }
    }
}
