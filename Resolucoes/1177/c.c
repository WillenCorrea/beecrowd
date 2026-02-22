#include <stdio.h>

int main() {
    int i,x,t,j;
    int n[100000];

    scanf("%d",&t);
    j = 0;
    for (x=0;x<1000;x++) {
        for (i=0;i<t;i++) {
            n[j] = i;
            j++;
        }
    }
    for (i=0;i<1000;i++)
        printf("N[%d] = %d\n",i,n[i]);
    return 0;
}