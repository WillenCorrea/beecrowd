#include <stdio.h>
#include <math.h>

int main() {
    int a;
    double b,x;

    scanf("%i",&a);
    b = 3.14159;
    x = (4/3.0)*b*(pow(a,3));

    printf("VOLUME = %.3lf\n",x);
}