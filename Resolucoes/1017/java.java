import java.util.*;
import java.lang.*;

public class Main{
    public static void main(String s[]){
        int dist,vel;
        Scanner sc = new Scanner(System.in);

        dist = sc.nextInt();
        vel = sc.nextInt();
        
        System.out.printf("%.3f\n",(dist*vel)/12.0);

        sc.close();
    }
}