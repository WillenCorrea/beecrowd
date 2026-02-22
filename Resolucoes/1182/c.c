#include <stdio.h>
#include <string.h>

int main() {
    int c,i,j;
    double res;
    double m[12][12];
    char op[1];

    res = 0;
    scanf("%d",&c);
    scanf(" %c",&op[0]);
    for (i=0;i<12;i++) {
        for (j=0;j<12;j++) {
            scanf("%lf",&m[i][j]);
        }
    }
    if (strcmp(op,"S")==0) {
        for (j=0;j<12;j++)
            res = res + m[j][c];
        printf("%.1lf\n",res);
    }
    else {
        for (j=0;j<12;j++)
            res = res + m[j][c];
        res = res / 12;
        printf("%.1lf\n",res);
    }
    return 0;
}