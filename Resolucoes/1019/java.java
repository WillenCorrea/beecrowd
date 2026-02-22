import java.util.*;

public class Main{
    public static void main(String s[]){
        int x,hora,min,seg;
        Scanner sc = new Scanner(System.in);

        x = sc.nextInt();
        
        System.out.printf("%d:",x/3600);
        x = x%3600;
        System.out.printf("%d:%d\n",x/60,x%60);
        
        sc.close();
    }
}