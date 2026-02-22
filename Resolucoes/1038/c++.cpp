#include <iostream>
#include <iomanip>

using namespace std;

int main() {
    int cod,quant;
    double total;

    cin >> cod;
    cin >> quant;
    if (cod==1)
        total = 4.0 * quant;
    else if (cod==2)
        total = 4.5 * quant;
    else if (cod==3)
        total = 5.0 * quant;
    else if (cod==4)
        total = 2.0 * quant;
    else if (cod==5)
        total = 1.5 * quant;
    cout << fixed << setprecision(2);
    cout << "Total: R$ " << total << endl;
    return 0;
}