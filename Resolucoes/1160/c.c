#include <stdio.h>

int main() {
    int T,PA,PB,Anos,i;
    double G1,G2;

    scanf("%d",&T);
    for (i=0;i<T;i++) {
        Anos=0;
        scanf("%d%d%lf%lf",&PA,&PB,&G1,&G2);
        while (PA<=PB && Anos<101) {
            PA = (int)((PA*(G1+100))/100);
            PB = (int)((PB*(G2+100))/100);
            Anos++;
        }
        if (Anos>100)
            printf("Mais de 1 seculo.\n");
        else
            printf("%d anos.\n",Anos);
    }
    return 0;
}