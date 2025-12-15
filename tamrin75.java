import java.util.Scanner;

public class tamrin75 {
    public static void main(String[] args) {
        for(int x=1;x<=7;x++){
            for(int y=1;y<=7;y++){
                int r=x*y;
                int p=1;
                int s=0;
                while(r>0){
                    int c=r%8;
                    s=s+c*p;
                    r=r/8;
                }
                System.out.println(s);
            }
        }
    }
}
