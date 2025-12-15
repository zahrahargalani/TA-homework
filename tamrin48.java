import java.util.Scanner;

public class tamrin48 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=input.nextInt();
        int s=1;
        int k=0;
        while(n>0){
            k=n%10;
            s=s*k;
            n=n/10;
        }
        System.out.println("s="+s);
    }
}
