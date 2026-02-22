import java.util.*;

public class Main{
    public static void main(String s[]){
        int a,b,c;
        Scanner sc = new Scanner(System.in);

        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        
        if(a>=b && a>=c)
            System.out.printf("%d eh o maior\n",a);
        else if(b>=a && b>=c)
            System.out.printf("%d eh o maior\n",b);
        else if(c>=b && c>=a)
            System.out.printf("%d eh o maior\n",c);

        sc.close();
    }
}