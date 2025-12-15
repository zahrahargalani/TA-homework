import java.util.Scanner;

public class tamrin59 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int p=2;
        while(n>1){
            int s=0;
            while(n%p==0){
                n=n/p;
                s++;
            }
            if(s>0){
                System.out.println(p+"^"+s+"*");
            }
            p++;

        }
    }
}
