import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pulo,quant,cano,sapo;
        boolean gameover;

        gameover = false;
        pulo = sc.nextInt();
        quant = sc.nextInt();
        sapo = sc.nextInt();
        for (int i=0;i<quant-1 && !gameover;i++) {
            cano = sc.nextInt();
            if (Math.abs(cano - sapo) <= pulo) {
                sapo = cano;
            } 
            else {
                gameover = true;
            }
        }
        if (gameover) {
            System.out.printf("GAME OVER\n");
        }
        else {
            System.out.printf("YOU WIN\n");
        }

        sc.close();
    }
}