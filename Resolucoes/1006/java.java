import java.util.*;

public class Main{
    public static void main(String s[]){
        double x,a,b,c;
        Scanner sc = new Scanner(System.in);

        a = sc.nextDouble();
        b = sc.nextDouble();
        c = sc.nextDouble();
        x = (((a*2)+(b*3))+(c*5))/10;

        System.out.printf("MEDIA = %.1f\n",x);

        sc.close();
    }
}