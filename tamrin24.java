import java.util.Scanner;
public class tamrin24 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int c = 0;
        for (int i = 1; i <= n; i=i+1) {
            if (n%i==0) {
                c++;
            }
        }
        if (c==2) {
            System.out.println("yes");
        }
        else {
            System.out.println("no");
        }

    }
}