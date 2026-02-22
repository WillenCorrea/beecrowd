import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,j,num,limp,limi,vet;
        int par[],impar[];

        par = new int[5];
        impar = new int[5];
        limp = 0;
        limi = 0;
        for (j=0;j<15;j++) {
            num = sc.nextInt();
            if (num%2==0) {
                par[limp] = num;
                limp++;
            }
            else {
                impar[limi] = num;
                limi++;
            }
            if (limp==5) {
                    for (i=0;i<5;i++)
                    System.out.printf("par[%d] = %d\n",i,par[i]);
                    limp = 0;
            }
            else if (limi==5) {
                    for (i=0;i<5;i++)
                    System.out.printf("impar[%d] = %d\n",i,impar[i]);
                    limi = 0;
            }
        }
        for (i=0;i<limi;i++)
            System.out.printf("impar[%d] = %d\n",i,impar[i]);
        for (i=0;i<limp;i++)
            System.out.printf("par[%d] = %d\n",i,par[i]);
    }
}