import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bm,bl,cm,cl,at,ba;
        int m[][],l[][];

        m = new int[100][100];
        l = new int[100][100];
        while (sc.hasNextInt()) {
            at = sc.nextInt();
            bm = sc.nextInt();
            bl = sc.nextInt();
            for (int i=0;i<bm;i++) {
                for (int j=0;j<at;j++) {
                    m[i][j] = sc.nextInt();
                }
            }
            for (int i=0;i<bl;i++) {
                for (int j=0;j<at;j++) {
                    l[i][j] = sc.nextInt();
                }
            }
            cm = sc.nextInt();
            cl = sc.nextInt();
            ba = sc.nextInt();
            cm--;
            cl--;
            ba--;
            if (m[cm][ba]>l[cl][ba]) {
                System.out.printf("Marcos\n");
            }
            else if (m[cm][ba]<l[cl][ba]) {
                System.out.printf("Leonardo\n");
            }
            else {
                System.out.printf("Empate\n");
            }
        }
    }
}