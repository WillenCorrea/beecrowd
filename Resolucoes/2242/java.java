import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String risada,graca;
        char riso[];

        risada = sc.nextLine();
        riso = risada.toCharArray();
        risada = "";
        for (int i=0;i<riso.length;i++) {
            if (riso[i]=='a' || riso[i]=='e' || riso[i]=='i' || riso[i]=='o' || riso[i]=='u')
                risada += riso[i];
        }
        riso = risada.toCharArray();
        risada = "";
        for (int i=riso.length-1;i>=0;i--) {
            risada += riso[i];
        }
        graca = new String(riso);
        if ((risada.equals(graca))) {
            System.out.printf("S\n");
        }
        else {
            System.out.printf("N\n");
        }
        
        sc.close();
    }
}