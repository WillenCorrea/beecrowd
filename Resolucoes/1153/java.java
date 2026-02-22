import java.util.*;

class Main {
    public static int fatorial(int n) {
        int fat = 1;
        
        for (int i=1;i<=n;i++) {
            fat = fat*i;
        }
        return fat;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int fat,n;

        n = sc.nextInt();
        System.out.printf("%d\n",fatorial(n));

        sc.close();
    }
}
