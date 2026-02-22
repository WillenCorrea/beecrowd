import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cpf,linha,propina1,propina2;
        char cripto[];
        double soma;
        int j,dec;
        boolean achei;

        achei = false;
        propina1 = "";
        propina2 = "";
        cpf = "";
        soma = 0;
        linha = sc.nextLine();
        cripto = linha.toCharArray();
        for (j=0; j < cripto.length && cpf.length() < 11; j++) {
            if (Character.isDigit(cripto[j])) {
                cpf += cripto[j];
            }
        }
        for (j=j,dec=0; j < cripto.length && dec < 3; j++) {
            if (Character.isDigit(cripto[j]) || cripto[j]=='.') {
                if (cripto[j]=='.' || achei) {
                    propina1 += cripto[j];
                    achei = true;
                    dec++;
                } 
                else {
                    propina1 += cripto[j];
                }
            }
        }
        achei = false;
        linha = sc.nextLine();
        cripto = linha.toCharArray();
        for (j=0,dec=0; j < cripto.length && dec < 3; j++) {
            if (Character.isDigit(cripto[j]) || cripto[j]=='.') {
                if (cripto[j]=='.' || achei) {
                    propina2 += cripto[j];
                    achei = true;
                    dec++;
                } 
                else {
                    propina2 += cripto[j];
                }
            }
        }
        if (propina1.isEmpty()) {
            propina1 = "0.0";
        }
        if (propina2.isEmpty()) {
            propina2 = "0.0";
        }
        soma = Double.parseDouble(propina1)+Double.parseDouble(propina2);

        System.out.printf("cpf %s\n%.2f\n", cpf, soma);

        sc.close();
    }
}