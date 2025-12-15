import java.util.Scanner;

public class tamrin67 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int count=0;
        for(int i=1;i<=100;i++){
            int n=input.nextInt();
            int p=0;
            while(n>0){
                int r=n%10;
                p=p*10+r;
                n=n/10;

            }
            if(p==n){
                count++;
            }
        }
        System.out.println(count);
    }
}
