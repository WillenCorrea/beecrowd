import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,x,t,j;
        int n[];
        
        n = new int[100000];
        t = sc.nextInt();
        j = 0;
        for (x=0;x<1000;x++) {
            for (i=0;i<t;i++) {
                n[j] = i;
                j++;
            }
        }
        for (i=0;i<1000;i++)
            System.out.printf("N[%d] = %d\n",i,n[i]);
    }
}