import java.util.*;
import java.lang.*;

public class Main{
    public static void main(String s[]){
        int x;
        Scanner sc = new Scanner(System.in);

        x = sc.nextInt();
        
        System.out.printf("%d minutos\n",x*2);

        sc.close();
    }
}