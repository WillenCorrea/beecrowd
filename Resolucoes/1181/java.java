import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l,i,j;
        double res;
        double m[][];
        String op;

        m = new double[12][12];
        res = 0;
        l = sc.nextInt();
        sc.nextLine();
        op = sc.nextLine();
        for (i=0;i<12;i++) {
            for (j=0;j<12;j++) {
                m[i][j] = sc.nextDouble();
            }
        }
        if (op.equals("S")) {
            for (j=0;j<12;j++)
                res += m[l][j];
            System.out.printf("%.1f\n",res);
        }
        else {
            for (j=0;j<12;j++)
                res += m[l][j];
            res = res / 12;
            System.out.printf("%.1f\n",res);
        }
    }
}