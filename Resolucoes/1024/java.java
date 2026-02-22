import java.util.*;

class Main {
    public static String criptografar(String frase) {
        String cripto;

        cripto = "";
        char[] fraseArray = frase.toCharArray();
        for (int i = 0; i < fraseArray.length; i++) {
            if (Character.isAlphabetic(fraseArray[i])) {
                fraseArray[i] = (char)(fraseArray[i] + 3); // Shift character by 3
            }
        }
        for (int i = fraseArray.length - 1; i >= 0; i--) {
            cripto += fraseArray[i];
        }
        for (int i = cripto.length() / 2; i < cripto.length(); i++) {
            cripto = cripto.substring(0, i) + (char)(cripto.charAt(i) - 1) + cripto.substring(i + 1);
        }
        return cripto;
    }
    
    public static void main(String[] args) {
        String frase;
        int n;
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        sc.skip("\n");

        for (int i = 0; i < n; i++) {
            frase = sc.nextLine();
            System.out.printf("%s\n",criptografar(frase));
        }

        sc.close();
    }
}
