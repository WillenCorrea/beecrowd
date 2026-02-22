#include <stdio.h>

int main() {
    int cod1,num1,cod2,num2;
    double val1,val2,tot1,tot2,total;

    scanf("%i %i %lf",&cod1,&num1,&val1);
    scanf("%i %i %lf",&cod2,&num2,&val2);
    tot1 = num1*val1;
    tot2 = num2*val2;
    total = tot1+tot2;
        
    printf("VALOR A PAGAR: R$ %.2lf\n",total);
}