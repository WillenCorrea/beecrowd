import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rep,cifra;
        String frase,traducao;
        char original[];
    
        rep = sc.nextInt();
        sc.nextLine();
        for (int i=0;i<rep;i++) {
            frase = sc.nextLine();
            cifra = sc.nextInt();
            sc.nextLine();
            original = frase.toCharArray();
            for (int j=0;j<original.length;j++) {
                original[j] = (char) ('A' + (original[j] - 'A' - cifra + 26) % 26);
            }
        traducao = new String(original);
        System.out.printf("%s\n",traducao);
        }

        sc.close();
    }
}