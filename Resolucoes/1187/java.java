import java.util.*;

class Main {
    public static void main(String[] args) {
        int p;
        Scanner sc = new Scanner(System.in);
        double res;
        double m[][];
        String op;

        p = 1;
        m = new double[12][12];
        res = 0;
        op = sc.nextLine();
        for (int i=0;i<12;i++) {
            for (int j=0;j<12;j++) {
                m[i][j] = sc.nextDouble();
            }
        }
        for (int i = 0; i < 5; i++) { 
            for (int j = p; j < 12 - p; j++) { 
                res += m[i][j]; 
            }
            p++;
        }
        if (op.equals("M")) 
            res = res / 30;
        System.out.printf("%.1f\n",res);
    }
}