#include <stdio.h>

int main() {
    int quant,a,b,c,i;

    a = 0;
    b = 1;
    scanf("%d",&quant);
    if (quant==1)
        printf("0\n");
    else if (quant==2)
        printf("0 1\n");
    else {
        printf("0 1");
        for (i=2;i<quant;i++) {
            c = a+b;
            printf(" %d",c);
            if (a>=b)
                b = c;
            else
                a = c;
        }
    printf("\n");
    }
    return 0;
}