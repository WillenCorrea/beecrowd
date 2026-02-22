import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int resp,goli,golg,viti,vitg,emp,quant;

        resp=1;
        viti=0;
        vitg=0;
        emp=0;
        quant=0;
        while (resp==1) {
            goli=0;
            golg=0;
            goli = sc.nextInt();
            golg = sc.nextInt();
            if (goli>golg)
                viti = viti+1;
            else if (golg>goli)
                vitg = vitg+1;
            else
                emp=emp+1;
            quant = quant+1;
            System.out.printf("Novo grenal (1-sim 2-nao)\n");
            resp = sc.nextInt();
        }
        System.out.printf("%d grenais\nInter:%d\nGremio:%d\nEmpates:%d\n",quant,viti,vitg,emp);
        if (viti>vitg)
            System.out.printf("Inter venceu mais\n");
        else if (vitg>viti)
            System.out.printf("Gremio venceu mais\n");
        else
            System.out.printf("Nao houve vencedor\n");

        sc.close();
    }
}
