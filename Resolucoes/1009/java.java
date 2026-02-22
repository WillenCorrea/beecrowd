import java.util.*;

public class Main{
    public static void main(String s[]){
        String  nome;
        double  sal,ven,total;
        Scanner sc = new Scanner(System.in);

        nome  = sc.nextLine();
        sal   = sc.nextDouble();
        ven   = sc.nextDouble();
        total = (ven*0.15)+sal;

        System.out.printf("TOTAL = R$ %.2f\n",total);

        sc.close();
    }
}