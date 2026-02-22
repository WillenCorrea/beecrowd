import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rep;
        String linha,num;
        char cal[];
        int soma;

        rep = sc.nextInt();
        sc.skip("\n");
        for (int i=0;i<rep;i++) {
            num = "";
            soma = 0;
            linha = sc.nextLine();
            cal = linha.toCharArray();
            for (int j=0,dec=0;j<cal.length; j++) {
                if (Character.isDigit(cal[j])) {
                    num += cal[j];
                } 
                else {
                    if (!num.isEmpty()) {
                        soma += Integer.parseInt(num);
                        num = "";
                    }
                }
            }
            if (!num.isEmpty()) {
                soma += Integer.parseInt(num);
            }
            System.out.printf("%d\n",soma);
        }
        sc.close();
    }
}