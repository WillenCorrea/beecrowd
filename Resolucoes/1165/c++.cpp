#include <iostream>
#include <cmath>

using namespace std;

int main()
{
    int r,i,n,limite;
    int ehPrimo;

    cin >> r;
    for (int j;j<r;j++) {
       cin >> n;
       ehPrimo = n!=0 && n!=1;
       i = 2;
       limite = sqrt(n);
       while (ehPrimo && i<=limite)
          if (n%i==0)
              ehPrimo = 0;
          else
              i++; 
       if (ehPrimo)
         cout << n << " eh primo" << endl;
       else
         cout << n << " nao eh primo" << endl;
    }
    return 0;
}