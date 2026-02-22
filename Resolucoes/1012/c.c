#include <stdio.h>
#include <math.h>

int main() {
    double a,b,c,AT,AC,AP,AQ,AR;

    scanf("%lf %lf %lf",&a,&b,&c);
    AT = (a*c)/2;
    AC = 3.14159*(pow(c,2));
    AP = ((a+b)*c)/2;
    AQ = b*b;
    AR = a*b;
    
    printf("TRIANGULO: %.3lf\nCIRCULO: %.3lf\nTRAPEZIO: %.3lf\nQUADRADO: %.3lf\nRETANGULO: %.3lf\n",AT,AC,AP,AQ,AR);
}