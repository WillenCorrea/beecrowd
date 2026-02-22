#include <stdio.h>

int main() {
    int a,b,c,ret,val;

    scanf("%d%d%d",&a,&b,&c);
    if (a+b>c && a+c>b && b+c>a) 
        val = 0;
    else {
        printf("Invalido\n");
        val = 1;
    }
    if (val==0) {
        if (a==b && b==c && c==a)
            printf("Valido-Equilatero\n");
        else if (a!=b && b!=c && c!=a)
            printf("Valido-Escaleno\n");
        else
            printf("Valido-Isoceles\n");

        if (a*a==(b*b)+(c*c) || b*b==(a*a)+(c*c) || c*c==(b*b)+(a*a))
            printf("Retangulo: S\n");
        else
            printf("Retangulo: N\n");
    }
    return 0;
}