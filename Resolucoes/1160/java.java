import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T,PA,PB,Anos,i;
        double G1,G2;

        T = sc.nextInt();
        for (i=0;i<T;i++) {
            Anos=0;
            PA = sc.nextInt();
            PB = sc.nextInt();
            G1 = sc.nextDouble();
            G2 = sc.nextDouble();
            while (PA<=PB && Anos<101) {
                PA = (int)((PA*(G1+100))/100);
                PB = (int)((PB*(G2+100))/100);
                Anos++;
            }
            if (Anos>100)
                System.out.printf("Mais de 1 seculo.\n");
            else
                System.out.printf("%d anos.\n",Anos);
        }

        sc.close();
    }
}
