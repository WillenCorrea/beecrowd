import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        n = sc.nextInt();

        for (int i = 1; i < 11; i++) {
            System.out.printf("%d x %d = %d\n",i,n,(i*n));
        }

        sc.close();
    }
}
