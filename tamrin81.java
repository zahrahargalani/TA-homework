import java.util.Scanner;

public class tamrin81 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=input.nextInt();
        int p=1;
        int s=0;
        while(n>0){
            if (n%10!=0){
                s=s+(n%10)*p;
                p=p*10;
                n=n/10;
            System.out.println(s);

            }
        }

    }
}
