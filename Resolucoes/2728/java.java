import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean bug,primeiro,segundo,terceiro,quarto,quinto;
        int i;
        String frase,palavra;

        while (sc.hasNextLine()) {
            primeiro = true;
            segundo = false;
            terceiro = false;
            quarto = false;
            quinto = false;
            bug = false;
            i = 0;
            palavra = "";
            frase = sc.nextLine();
            for (i = i; i < frase.length() && primeiro && !bug; i++) {
                if (frase.charAt(i)=='-') {
                    if (palavra.charAt(0)=='c' || palavra.charAt(0)=='C') {
                        primeiro = false;
                        segundo = true;
                        palavra += frase.charAt(i);
                        palavra = "";
                    }
                    else {
                        if (palavra.charAt(palavra.length()-1)=='c' || palavra.charAt(palavra.length()-1)=='C') {
                            primeiro = false;
                            segundo = true;
                            palavra += frase.charAt(i);
                            palavra = "";
                        }
                        else {
                            bug = true;
                        }
                    }
                }
                else {
                    palavra += frase.charAt(i);
                }
            }
            for (i = i; i < frase.length() && segundo && !bug; i++) {
                if (frase.charAt(i)=='-') {
                    if (palavra.charAt(0)=='o' || palavra.charAt(0)=='O') {
                        segundo = false;
                        terceiro = true;
                        palavra += frase.charAt(i);
                        palavra = "";
                    }
                    else {
                        if (palavra.charAt(palavra.length()-1)=='o' || palavra.charAt(palavra.length()-1)=='O') {
                            segundo = false;
                            terceiro = true;
                            palavra += frase.charAt(i);
                            palavra = "";
                        }
                        else {
                            bug = true;
                        }
                    }
                }
                else {
                    palavra += frase.charAt(i);
                }
            }
            for (i = i; i < frase.length() && terceiro && !bug; i++) {
                if (frase.charAt(i)=='-') {
                    if (palavra.charAt(0)=='b' || palavra.charAt(0)=='B') {
                        terceiro = false;
                        quarto = true;
                        palavra += frase.charAt(i);
                        palavra = "";
                    }
                    else {
                        if (palavra.charAt(palavra.length()-1)=='b' || palavra.charAt(palavra.length()-1)=='B') {
                            terceiro = false;
                            quarto = true;
                            palavra += frase.charAt(i);
                            palavra = "";
                        }
                        else {
                            bug = true;
                        }
                    }
                }
                else {
                    palavra += frase.charAt(i);
                }
            }
            for (i = i; i < frase.length() && quarto && !bug; i++) {
                if (frase.charAt(i)=='-') {
                    if (palavra.charAt(0)=='o' || palavra.charAt(0)=='O') {
                        quarto = false;
                        quinto = true;
                        palavra += frase.charAt(i);
                        palavra = "";
                    }
                    else {
                        if (palavra.charAt(palavra.length()-1)=='o' || palavra.charAt(palavra.length()-1)=='O') {
                            quarto = false;
                            quinto = true;
                            palavra += frase.charAt(i);
                            palavra = "";
                        }
                        else {
                            bug = true;
                        }
                    }
                }
                else {
                    palavra += frase.charAt(i);
                }
            }
            for (i = i; i < frase.length() && quinto && !bug; i++) {
                    palavra += frase.charAt(i);
            }
            if (!bug) {
                if (palavra.charAt(0)=='l' || palavra.charAt(0)=='L') {
                    quinto = false;
                }
                else {
                    if (palavra.charAt(palavra.length()-1)=='l' || palavra.charAt(palavra.length()-1)=='L') {
                        quinto = false;
                    }
                    else {
                        bug = true;
                    }
                }
            }
            if (bug) {
                System.out.printf("BUG\n");
            }
            else {
                System.out.printf("GRACE HOPPER\n");
            }
        }
        
        sc.close();
    }
}