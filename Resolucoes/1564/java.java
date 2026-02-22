import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rec;
    
        while (sc.hasNextInt()) {
            rec = sc.nextInt();
            if (rec==0) {
                System.out.printf("vai ter copa!\n");
            }
            else {
                System.out.printf("vai ter duas!\n");
            }
        }

        sc.close();
    }
}