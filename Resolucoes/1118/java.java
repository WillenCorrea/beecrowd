import java.util.*;

class Main {
    public static double verificarNota(double nota) {


        if (nota>=0 && nota<=10) {
            return nota;
        }
        else {
            System.out.printf("nota invalida\n");
            return -1;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota,nota1,nota2;
        int rep;

        rep = 1;
        while (rep==1) {
            nota1 = -1;
            nota2 = -1;
            while (nota1==-1) {
                nota = sc.nextDouble();
                nota1 = verificarNota(nota);
            }
            while (nota2==-1) {
                nota = sc.nextDouble();
                nota2 = verificarNota(nota);
            }
            System.out.printf("media = %.2f\n",((nota1+nota2)/2));
            do {
                System.out.printf("novo calculo (1-sim 2-nao)\n");
                rep = sc.nextInt();
            } while (rep<1 || rep>2);
        }

        sc.close();
    }
}