import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rep,r1,r2;
    
        rep = sc.nextInt();
        for (int i=0;i<rep;i++) {
            r1 = sc.nextInt();
            r2 = sc.nextInt();
            System.out.printf("%d\n",r1+r2);
        }

        sc.close();
    }
}