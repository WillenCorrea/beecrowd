#include <stdio.h>

int main() {
    char a[10];
    double b,c,x;

    scanf("%s",a);
    scanf("%lf",&b);
    scanf("%lf",&c);
    x = b+0.15*c;

    printf("TOTAL = R$ %.2lf\n",x);
}