import java.util.*;

public class Main{
    public static void main(String s[]){
        int x,a,b;
        Scanner sc = new Scanner(System.in);

        a = sc.nextInt();
        b = sc.nextInt();
        x = a * b;

        System.out.printf("PROD = %d\n",x);

        sc.close();
    }
}