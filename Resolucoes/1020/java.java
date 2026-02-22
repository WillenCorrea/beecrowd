import java.util.*;

public class Main{
    public static void main(String s[]){
        int x,hora,min,seg;
        Scanner sc = new Scanner(System.in);

        x = sc.nextInt();
        
        System.out.printf("%d ano(s)\n",x/365);
        x = x%365;
        System.out.printf("%d mes(es)\n%d dia(s)\n",x/30,x%30);
        
        sc.close();
    }
}