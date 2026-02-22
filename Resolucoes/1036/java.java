import java.util.*;
import java.lang.*;

public class Main {
    public static void main(String[] args) {
        double delta,x1,x2,a,b,c;
        Scanner sc = new Scanner(System.in);

        a = sc.nextDouble();
        b = sc.nextDouble();
        c = sc.nextDouble();

        delta = (Math.sqrt((Math.pow(b,2))-(4*a*c)));
        if(a!=0 && delta>=0) {
            x1 = ((-1*b)+delta)/(2*a);
            x2 = ((-1*b)-delta)/(2*a);
    
            System.out.printf("R1 = %.5f\nR2 = %.5f\n",x1,x2);
        }
        else {
            System.out.printf("Impossivel calcular\n");
        }
        
        sc.close();
    }
}
