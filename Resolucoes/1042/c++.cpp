#include <iostream>
#include <iomanip>

using namespace std;

int main() {
    int a,b,c,menor,maior,meio;

    cin >> a >> b >> c;
    if (a>b && a>c)
        maior = a;
    else if (b>a && b>c)
        maior = b;
    else
        maior = c;
    if (a<b && a<c)
        menor = a;
    else if (b<a && b<c)
        menor = b;
    else
        menor = c;
    meio = a + b + c - menor - maior;
    cout << menor << endl << meio << endl << maior << endl << endl << a << endl << b << endl << c << endl;
    return 0;
}