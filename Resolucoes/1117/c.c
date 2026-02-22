#include <stdio.h>

int main() {
    double vrf,n1,n2,media;

    n1=30;
    n2=0;
        
    while (n2==0) {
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
    return 0;
}