#include <iostream>
#include <iomanip>

using namespace std;

int main() {
    char ope;
    int coluna;
    double total;
    double matriz[12][12];

    cin >> coluna;
    cin >> ope;
    for (int i=0;i<12;i++) {
        for (int j=0;j<12;j++) {
            cin >> matriz[i][j];
        }
    }
    cout << fixed << setprecision(1);
    for (int i=0;i<12;i++)
            total = total + matriz[i][coluna];
    if (ope=='S')
        cout << total << endl;
    else {
        cout << total/12 << endl;
    }
    return 0;
}