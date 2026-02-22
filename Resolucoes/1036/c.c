#include <stdio.h>
#include <math.h>

int main() {
  double a,b,c,r1,r2,delta;

   scanf("%lf%lf%lf",&a,&b,&c);
   delta = (pow(b,2)-4.0*a*c);
   if (delta>=0 && a>0) {
     r1 = (-b+(sqrt(delta)))/(2.0*a);
     r2 = (-b-(sqrt(delta)))/(2.0*a);
     printf("R1 = %.5lf\nR2 = %.5lf\n",r1,r2);
   }  
   else
       printf("Impossivel calcular\n");
    return 0;
}