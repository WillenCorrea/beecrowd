#include <stdio.h>

int main() {
    int i,n,men,pos;
    int x[1000];

    scanf("%d",&n);
    for (i=0;i<n;i++)
        scanf("%d",&x[i]);
    men = x[0];
    pos = 0;
    for (i=0;i<n;i++)
        if (men>x[i]) {
            men = x[i];
            pos = i;
        }
    printf("Menor valor: %d\nPosicao: %d\n",men,pos);
    return 0;
}