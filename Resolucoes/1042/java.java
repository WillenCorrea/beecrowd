import java.util.*;

public class Main {
    public static void main(String[] args) {
        int x,y,z,a,b,c;
        Scanner sc = new Scanner(System.in);

        x = sc.nextInt();
        y = sc.nextInt();
        z = sc.nextInt();

        if(x<y && x<z) {
            a = x;
            if (y<z) {
                b = y;
                c = z;
            }
            else {
                b = z;
                c = y;
            }
        }
        else if (y<x && y<z) {
            a = y;
            if (x<z) {
                b = x;
                c = z;
            }
            else {
                b = z;
                c = x;
            }
        }
        else {
            a = z;
            if (x<y) {
                b = x;
                c = y;
            }
            else {
                b = y;
                c = x;
            }
        }

        System.out.printf("%d\n%d\n%d\n\n%d\n%d\n%d\n",a,b,c,x,y,z);
        
        sc.close();
    }
}
