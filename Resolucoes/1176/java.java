import java.util.*;
import java.lang.*;
import java.io.*;


class Main {
    public static void main(String[] args) {
        int rep,pos,i;
        double fib[];
        Scanner sc = new Scanner(System.in);

        rep = sc.nextInt();
        fib = new double[65];
        fib[0] = 0;
        fib[1] = 1;
        fib[2] = 1;
        for (i=3;i<65;i++)
            fib[i] = fib[i-2]+fib[i-1];
        for (i=0;i<rep;i++) {
            pos = sc.nextInt();
            System.out.printf("Fib(%d) = %.0f\n",pos,fib[pos]);
        }
    }
}