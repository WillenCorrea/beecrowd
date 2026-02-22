#include <stdio.h>

int main() {
    int i,j;
    int n[20];

    j = 0;
    for (i=0;i<20;i++) 
        scanf("%i",&n[i]);
    for (i=19;i>=0;i--) {
        printf("N[%i] = %i\n",j,n[i]);
        j++;
    }
    return 0;
}