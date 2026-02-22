import java.util.*;

public class Main{
    public static void main(String s[]){
        int x,a,b,c,d;
        Scanner sc = new Scanner(System.in);

        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        d = sc.nextInt();
        x = (a*b)-(c*d);

        System.out.printf("DIFERENCA = %d\n",x);

        sc.close();
    }
}