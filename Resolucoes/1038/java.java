import java.util.*;

public class Main {
    public static double menu(int cod,int quant) {
        switch(cod) {
            case 1:
                return (quant*4.00);
            case 2:
                return (quant*4.50);
            case 3:
                return (quant*5.00);
            case 4:
                return (quant*2.00);
            case 5:
                return (quant*1.50);
            default:
                return 0;
        }
    }
    
    public static void main(String[] args) {
        int cod,quant;
        Scanner sc = new Scanner(System.in);

        cod = sc.nextInt();
        quant = sc.nextInt();
        System.out.printf("Total: R$ %.2f\n",menu(cod,quant));
        
        sc.close();
    }
}
