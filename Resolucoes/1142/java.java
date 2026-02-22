import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rep,primeiro,segundo,terceiro;
    
        rep = sc.nextInt();
        primeiro = 1;
        segundo = 2;
        terceiro = 3;
        for (int i=0;i<rep;i++) {
            System.out.printf("%d %d %d PUM\n",primeiro+(4*i),segundo+(4*i),terceiro+(4*i));
        }

        sc.close();
    }
}