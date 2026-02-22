import java.util.*;
import java.lang.*;

class Main {
    public static String descriptografar(String frase) {
        char original[];
        
        original = frase.toCharArray();
        StringBuilder traducao = new StringBuilder();
        for (int j=original.length-1;j>=0;j--) {
            if (Character.isLowerCase(original[j])) {
                traducao.append(original[j]);
            }
        }
        return (traducao.toString());
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase;
        int rep;
    
        rep = sc.nextInt();
        sc.nextLine();
        for (int i=0;i<rep;i++) {
            frase = sc.nextLine();
            System.out.printf("%s\n",descriptografar(frase));
        }

        sc.close();
    }
}