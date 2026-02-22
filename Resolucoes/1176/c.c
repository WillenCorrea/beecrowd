#include <stdio.h>

int main() {
    int rep,pos,i;
    double fib[65];

    scanf("%i",&rep);
    fib[0] = 0;
    fib[1] = 1;
    fib[2] = 1;
    for (i=3;i<65;i++)
        fib[i] = fib[i-2]+fib[i-1];
    for (i=0;i<rep;i++) {
        scanf("%d",&pos);
        printf("Fib(%d) = %.0lf\n",pos,fib[pos]);
    }
    return 0;
}