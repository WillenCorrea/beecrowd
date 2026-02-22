import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,m;
        int campo[][];
        int bombas;
        
        while (sc.hasNextInt()) {
            n = sc.nextInt();
            m = sc.nextInt();
            campo = new int[n][m];
            
            for (int i=0;i<n;i++) {
                for (int j=0;j<m;j++) {
                    campo[i][j] = sc.nextInt();
                }
            }

            for (int i=0;i<n;i++) {
                for (int j=0;j<m;j++) {
                    bombas = 0;
                    if (campo[i][j]==1)
                        bombas = 9;
                    else {
                        if (i==0 && i==n-1) {
                            
                        } else if (i==0) {
                            if (campo[i+1][j]==1)
                                bombas ++;
                        }
                        else if (i==n-1) {
                            if (campo[i-1][j]==1)
                                bombas ++;
                        }
                        else {
                            if (campo[i+1][j]==1)
                                bombas ++;
                            if (campo[i-1][j]==1)
                                bombas ++;
                        }
                        if (j==0 && j==m-1) {
                            
                        } else if (j==0) {
                            if (campo[i][j+1]==1)
                                bombas ++;
                        }
                        else if (j==m-1) {
                            if (campo[i][j-1]==1)
                                bombas ++;
                        }
                        else {
                            if (campo[i][j+1]==1)
                                bombas ++;
                            if (campo[i][j-1]==1)
                                bombas ++;
                        }
                    }
                    System.out.printf("%d",bombas);
                }
                System.out.printf("\n");
            }
            campo = null;
        }
    }
}