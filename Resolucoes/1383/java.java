import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m[][];
        int l,c,ct,n;
        boolean ocorreu[];
        boolean valido;

        m = new int[9][9];
        ocorreu = new boolean[9];
        n = sc.nextInt();
        for (ct=1;ct<=n;ct++) {
            for (l=0;l<9;l++) {
                for(c=0;c<9;c++) {
                    m[l][c] = sc.nextInt();
                }
            }

            valido = true;
            c = 0;
            while (valido && c<9) {
                for (int i=0;i<9;i++)
                    ocorreu[i] = false;
                l = 0;
                while (valido && l<9) {
                    int d = m[l][c]-1;
                    if (!ocorreu[d])
                        ocorreu[d] = true;
                    else
                        valido = false;
                    l++;
                }
                c++;
            }

            l = 0;
            while (valido && l<9) {
                c = 0;
                while (valido && c<9) {
                    for (int i=0;i<9;i++)
                        ocorreu[i] = false;
                    for (int y=0;valido && y<3;y++) {
                        for (int x=0;valido && x<3;x++) {
                            int d = m[l+y][c+x]-1;
                            if (!ocorreu[d])
                                ocorreu[d] = true;
                            else
                                valido = false;
                        }
                    }
                c+=3;
                }
            l+=3;
            }

            System.out.printf("Instancia %d\n",ct);
            if (valido)
                System.out.printf("SIM\n\n");
            else
                System.out.printf("NAO\n\n");
        }
    }
}