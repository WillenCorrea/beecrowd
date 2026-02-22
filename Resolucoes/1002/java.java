import java.util.*;

public class Main{
    public static void main(String s[]){
        double x,a;
        Scanner sc = new Scanner(System.in);

        x = sc.nextDouble();
        a = 3.14159*(x*x);

        System.out.printf("A=%.4f\n",a);

        sc.close();
    }
}