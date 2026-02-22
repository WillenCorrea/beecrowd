import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d,n,led;
        String numero;
        char digito;

        n = sc.nextInt();
        sc.skip("\n");
        for (int i=0;i<n;i++) {
            led = 0;
            numero = sc.nextLine();
            for (int j=0;j<numero.length();j++) {
                digito = numero.charAt(j);
                d = digito - '0';
                switch (d) {
                    case 1:
                        led += 2;
                        break;
                    case 2:
                        led += 5;
                        break;
                    case 3:
                        led += 5;
                        break;
                    case 4:
                        led += 4;
                        break;
                    case 5:
                        led += 5;
                        break;
                    case 6:
                        led += 6;
                        break;
                    case 7:
                        led += 3;
                        break;
                    case 8:
                        led += 7;
                        break;
                    case 9:
                        led += 6;
                        break;
                    case 0:
                        led += 6;
                        break;
                }
            }
            System.out.printf("%d leds\n",led);
        }

        sc.close();
    }
}
