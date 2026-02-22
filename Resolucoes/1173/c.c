#include <stdio.h>

int main() {
    int i;
    int N[10];

    i = 0;
    scanf("%i",&N[i]);
    printf("N[%i] = %i\n",i,N[i]);
    for (i=1;i<10;i++) {
        N[i] = N[i-1]*2;
        printf("N[%i] = %i\n",i,N[i]);
    }
    return 0;
}