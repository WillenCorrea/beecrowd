import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p,i,j;
        double res;
        double m[][];
        String op;

        m = new double[12][12];
        p = 5;
        res = 0;
        op = sc.nextLine();
        for (i=0;i<12;i++) {
            for (j=0;j<12;j++) {
                m[i][j] = sc.nextDouble();
            }
        }
        for (i=7;i<12;i++) {
            for (j=p;j<12-p;j++) {
                res = res + m[i][j];
            }
            p--;
        }
        if (op.equals("M")) 
            res = res / 30;
        System.out.printf("%.1f\n",res);
    }
}