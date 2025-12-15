import java.util.Scanner;

public class tamrin40 {
    public static void main(String[]args) {
        int count = 0;
        int x = 1;
        while (count < 50) {
            int c = 0;
            for (int y = 1; y <= x; y++) {
                if (x % y == 0) {
                    c++;
                }
            }
            if (c == 2) {
                x++;
            }
            System.out.println(x - 1);
        }


    }
}