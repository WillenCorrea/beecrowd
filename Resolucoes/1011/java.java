import java.util.*;

public class Main{
    public static void main(String s[]){
        long x;
        double vol;
        Scanner sc = new Scanner(System.in);

        x = sc.nextInt();
        vol = (4*3.14159*(x*x*x))/3;
        
        System.out.printf("VOLUME = %.3f\n",vol);

        sc.close();
    }
}