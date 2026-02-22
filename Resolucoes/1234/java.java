import java.util.*;

class Main {
    public static void danca(String frase) {
        boolean maiusculo;
        char chars[];
        
        maiusculo = true;
        chars = frase.toCharArray();
        for (int i=0;i<frase.length();i++) {
            if (Character.isLetter(chars[i]) && maiusculo) {
                chars[i] = Character.toUpperCase(chars[i]);
                 maiusculo = false;
            }
            else if (Character.isLetter(chars[i]) && !maiusculo) {
                chars[i] = Character.toLowerCase(chars[i]);
                maiusculo = true;
            }
        }
        System.out.println(new String(chars));
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase;

        while (sc.hasNextLine()) {
            frase = sc.nextLine();
            danca(frase);
        }

        sc.close();
    }
}
