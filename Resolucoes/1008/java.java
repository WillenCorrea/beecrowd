import java.util.*;

public class Main{
    public static void main(String s[]){
        int num,hor;
        double val,sal;
        Scanner sc = new Scanner(System.in);

        num = sc.nextInt();
        hor = sc.nextInt();
        val = sc.nextDouble();
        sal = (val*hor);

        System.out.printf("NUMBER = %d\nSALARY = U$ %.2f\n",num,sal);

        sc.close();
    }
}