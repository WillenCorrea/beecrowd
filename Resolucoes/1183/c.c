#include <stdio.h>

int main() {
    int i,j;
    double res;
    double m[12][12];
    char op;

    res = 0;
    scanf(" %c",&op);
    for (i=0;i<12;i++) {
        for (j=0;j<12;j++) {
            scanf("%lf",&m[i][j]);
        }
    }
    for (i=0;i<12;i++) {
        for (j=i+1;j<12;j++) {
            res = res + m[i][j];
        }
    }
    if (op=='M') 
        res = res / 66;
    printf("%.1lf\n",res);
    
    return 0;
}