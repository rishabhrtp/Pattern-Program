import java.util.Scanner;

public class Pattern12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choose;
        do{
            System.out.println("Enter the number: ");
            int n = sc.nextInt();
            printPattern(n);
            System.out.println("Do you want to continue Press 1");
            choose = sc.nextInt();
        }while(choose==1);
    }
    public static void printPattern(int n){
        if(n%2==0){
            System.out.println("Pattern is not possible for even rows");
            return;
        }
        int mid= n/2 + 1;
        for(int i=1;i<=n; i++){
            for(int j=1; j<=n; j++){
                if(i==mid || j==mid || i==1 && j>mid || j==n && i>mid || i==n && j<mid || j==1 && i<mid)
                System.out.print("* ");
                else
                    System.out.print("  "); //double space should be given otherwise it occupies the space of *.
            }
            System.out.println();
        }
    }
}
