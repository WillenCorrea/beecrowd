import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nome;
        double dif,total,menor,maior,n1,n2,n3,n4,n5,n6,n7;
        int rep;

        rep = sc.nextInt();
        for (int i=0;i<rep;i++) {
            sc.nextLine();
            nome = sc.nextLine();
            dif = sc.nextDouble();
            n1 = sc.nextDouble();
            n2 = sc.nextDouble();
            n3 = sc.nextDouble();
            n4 = sc.nextDouble();
            n5 = sc.nextDouble();
            n6 = sc.nextDouble();
            n7 = sc.nextDouble();

            double[] n = {n1, n2, n3, n4, n5, n6, n7};
            
            menor = Arrays.stream(n).min().getAsDouble();
            maior = Arrays.stream(n).max().getAsDouble();

            for (int j = 0; j < n.length; j++) {
                if (n[j] == menor || n[j] == maior) {
                    n[j] = 0;
                }
            }
            
            total = Arrays.stream(n).sum() * dif;
            System.out.printf("%s %.2f\n",nome,total);
        }
        
        sc.close();
    }
}