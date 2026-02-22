import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quant,a,b,c,i;

        a = 0;
        b = 1;
        quant = sc.nextInt();
        if (quant==1)
            System.out.printf("0\n");
        else if (quant==2)
            System.out.printf("0 1\n");
        else {
            System.out.printf("0 1");
            for (i=2;i<quant;i++) {
                c = a+b;
                System.out.printf(" %d",c);
                if (a>=b)
                    b = c;
                else
                    a = c;
            }
        System.out.printf("\n");
        }

        sc.close();
    }
}
