#include <stdio.h>

int main() {
    int i,j,num,limp,limi,vet;
    int par[5],impar[5];

    limp = 0;
    limi = 0;
    for (j=0;j<15;j++) {
        scanf("%d",&num);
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
                printf("par[%d] = %d\n",i,par[i]);
                limp = 0;
        }
        else if (limi==5) {
                for (i=0;i<5;i++)
                printf("impar[%d] = %d\n",i,impar[i]);
                limi = 0;
        }
    }
    for (i=0;i<limi;i++)
        printf("impar[%d] = %d\n",i,impar[i]);
    for (i=0;i<limp;i++)
        printf("par[%d] = %d\n",i,par[i]);
    return 0;
}