import java.util.*;

public class Main {
    public static void main(String[] args) {
        double n1,n2,n3,n4,nrec,media;
        double parteDecimal;
        Scanner sc = new Scanner(System.in);

        n1 = sc.nextDouble();
        n2 = sc.nextDouble();
        n3 = sc.nextDouble();
        n4 = sc.nextDouble();

        media = ((n1*2)+(n2*3)+(n3*4)+(n4*1))/10;
        parteDecimal = (media*10) - Math.floor((media*10));
        if (parteDecimal == 0.5) {
            media -= 0.05;
        }
        System.out.printf("Media: %.1f\n",media);
        if (media>=7) {
            System.out.printf("Aluno aprovado.\n");
        }
        else if (media<5) {
            System.out.printf("Aluno reprovado.\n");
        }
        else {
            System.out.printf("Aluno em exame.\n");
            nrec = sc.nextDouble();
            System.out.printf("Nota do exame: %.1f\n",nrec);
            media = (media+nrec)/2;
            if (media>5) {
                System.out.printf("Aluno aprovado.\n");
            }
            else {
                System.out.printf("Aluno reprovado.\n");
            }
            System.out.printf("Media final: %.1f\n",media);
        }
        
        sc.close();
    }
}
