#include <stdio.h>

int main() {
    double vrf,n1,n2,media;
    int pergunta;

    pergunta=1;
    while (pergunta==1) {
        n1=30;
        n2=30;
        
        while (n2==30) {
            scanf("%lf",&vrf);
            if (vrf<=10 && vrf>=0)
                if (n1==30)
                    n1 = vrf;
                else
                    n2 = vrf;
            else
                printf("nota invalida\n");
        }
        media = (n1+n2)/2;
        printf("media = %.2lf\n",media);
        printf("novo calculo (1-sim 2-nao)\n");
        scanf("%d",&pergunta);
        while (pergunta!=1 && pergunta!=2) {
            printf("novo calculo (1-sim 2-nao)\n");
            scanf("%d",&pergunta);
        }
    }
    return 0;
}