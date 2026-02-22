#include <stdio.h>

int main() {
    int resp,goli,golg,viti,vitg,emp,quant;

    resp=1;
    viti=0;
    vitg=0;
    emp=0;
    quant=0;
    while (resp==1) {
        goli=0;
        golg=0;
        scanf("%d%d",&goli,&golg);
        if (goli>golg)
            viti = viti+1;
        else if (golg>goli)
            vitg = vitg+1;
        else
            emp=emp+1;
        quant = quant+1;
        printf("Novo grenal (1-sim 2-nao)\n");
        scanf("%d",&resp);
    }
    printf("%d grenais\nInter:%d\nGremio:%d\nEmpates:%d\n",quant,viti,vitg,emp);
    if (viti>vitg)
        printf("Inter venceu mais\n");
    else if (vitg>viti)
        printf("Gremio venceu mais\n");
    else
        printf("Nao houve vencedor\n");
    return 0;
}