#include <stdio.h>

int main() {
    int a,b;
    double c,x;

    scanf("%i",&a);
    scanf("%i",&b);
    scanf("%lf",&c);
    x = b*c;

    printf("NUMBER = %i\n",a);
    printf("SALARY = U$ %.2lf\n",x);
}