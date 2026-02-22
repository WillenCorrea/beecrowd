import java.util.*;

public class Main{
    public static void main(String s[]){
        int cod1,cod2,quant1,quant2;
        double  val1,val2,total;
        Scanner sc = new Scanner(System.in);

        cod1   = sc.nextInt();
        quant1 = sc.nextInt();
        val1   = sc.nextDouble();
        cod2   = sc.nextInt();
        quant2 = sc.nextInt();
        val2   = sc.nextDouble();
        total = (quant1*val1)+(quant2*val2);
        
        System.out.printf("VALOR A PAGAR: R$ %.2f\n",total);

        sc.close();
    }
}