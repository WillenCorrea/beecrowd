import java.util.*;

public class Main{
    public static void main(String s[]){
        int dist;
        double comb;
        Scanner sc = new Scanner(System.in);

        dist = sc.nextInt();
        comb = sc.nextDouble();
        
        System.out.printf("%.3f km/l\n",(dist/comb));

        sc.close();
    }
}