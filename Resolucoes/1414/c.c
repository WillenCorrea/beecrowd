#include <stdio.h>

int main() {
    int emp,pontotal,pon,times,part,i;
    char time[10];

    do {
        emp=0;
        pontotal=0;
        scanf("%d%d",&times,&part);
        if (times!=0) {
            for (i=0;i<times;i++) {
                scanf("%s%d",time,&pon);
                pontotal = pontotal + pon;
            }
            emp = ((3*part)-pontotal);
            printf("%d\n",emp);
        }
    } while (times!=0);
    return 0;
}