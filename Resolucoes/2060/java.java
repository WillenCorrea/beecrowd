import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quant,mult2=0,mult3=0,mult4=0,mult5=0,num;

        quant = sc.nextInt();
        for (int i=0;i<quant;i++) {
            num = sc.nextInt();
            if (num%2==0)
                mult2++;
            if (num%3==0)
                mult3++;
            if (num%4==0)
                mult4++;
            if (num%5==0)
                mult5++;
        }
        System.out.printf("%d Multiplo(s) de 2\n%d Multiplo(s) de 3\n%d Multiplo(s) de 4\n%d Multiplo(s) de 5\n",mult2,mult3,mult4,mult5);

        sc.close();
    }
}