#include<iostream>
#include<iomanip>

using namespace std;

int main() {
    int a,b,c,d,x;

    cout << fixed << setprecision(1);
    cin >> a;
    cin >> b;
    cin >> c;
    cin >> d;
    x = (a*b-c*d);
    cout << "DIFERENCA = " << x << endl;
    return 0;
}