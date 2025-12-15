import java.util.Scanner;

public class tamrin41 {
    public static void main(String[] args) {
        int a = 1;
        int b = 1;
        System.out.println(a);
        System.out.println(b);
        int c = 0;
        int count = 3;
        while (count <= 50) {
            c = a + b;
            System.out.println(c);
            a = b;
            b = c;
            count++;

        }
    }
}

