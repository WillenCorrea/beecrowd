#include <stdio.h>
#include <math.h>

int main() {
    double a,b,x;

    scanf("%lf",&a);
    b = 3.14159;
    x = (pow(a,2))*b;

    printf("A=%.4lf\n",x);
}