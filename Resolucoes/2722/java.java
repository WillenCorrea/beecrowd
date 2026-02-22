import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rep;
        String nome,sobrenome,fim;
        char cifraN[],cifraS[];
        int soma,cifra;

        rep = sc.nextInt();
        sc.skip("\n");
        for (int i=0;i<rep;i++) {
            fim = "";
            nome = sc.nextLine();
            sobrenome= sc.nextLine();
            cifraN = nome.toCharArray();
            cifraS = sobrenome.toCharArray();
            for (int j=0;j<cifraN.length;j+=2) {
                cifra = j;
                fim += cifraN[cifra];
                fim += cifraN[cifra+1];
                if (cifraS.length==cifraN.length) {
                    fim += cifraS[cifra];
                    fim += cifraS[cifra+1];
                }
                else if (j+2==cifraN.length) {
                    fim += cifraS[cifra];
                }
                else {
                    fim += cifraS[cifra];
                    fim += cifraS[cifra+1];
                }
            }
            System.out.printf("%s\n",fim);
        }
        sc.close();
    }
}