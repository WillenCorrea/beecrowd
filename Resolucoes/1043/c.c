#include <stdio.h>

int main() {
    double a,b,c,x;

    scanf("%lf%lf%lf",&a,&b,&c);
    if (a+b>c && a+c>b && b+c>a) 
    {
        x = a+b+c;
        printf("Perimetro = %.1lf\n",x);
    }
    else
    {
        x = (a+b)*c/2;
        printf("Area = %.1lf\n",x);
    }
    return 0;
}