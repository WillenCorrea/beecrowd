import java.util.*;

class Main {
    public static boolean primo(int n) {
        boolean ehPrimo = true;
        int i,limite;
        
        if (n!=0 && n!=1)
            ehPrimo = true;
        i = 2;
        limite = (int)(Math.sqrt(n));
        while (ehPrimo && i<=limite) {
            if (n%i==0)
                ehPrimo = false;
            else
                i++;
        }
        return ehPrimo;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r,n;

        r = sc.nextInt();
        for (int j=0;j<r;j++) {
            n = sc.nextInt();  
            if (primo(n))
                System.out.printf("%d eh primo\n",n);
            else
                System.out.printf("%d nao eh primo\n",n);
        }

        sc.close();
    }
}
