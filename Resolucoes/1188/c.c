#include <stdio.h>

int main() {
    int p,i,j;
    double res;
    double m[12][12];
    char op;

    p = 5;
    res = 0;
    scanf(" %c",&op);
    for (i=0;i<12;i++) {
        for (j=0;j<12;j++) {
            scanf("%lf",&m[i][j]);
        }
    }
    for (i=7;i<12;i++) {
        for (j=p;j<12-p;j++) {
            res = res + m[i][j];
        }
        p--;
    }
    if (op=='M') 
        res = res / 30;
    printf("%.1lf\n",res);
    
    return 0;
}