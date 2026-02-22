#include <iostream>
#include <iomanip>

using namespace std;

int main() {
    double vrf,n1,n2,media;

    n1 = -1.0;
    n2 = -1.0;
    cout << fixed << setprecision(2);
    do {
        cin >> vrf;
        if (vrf>=0 && vrf<=10) {
            if (n1==-1.0)
                n1 = vrf;
            else
                n2 = vrf;
        } 
        else 
            cout << "nota invalida" << endl;
    } while (n2==-1.0);
    media = (n1+n2)/2;
    cout << "media = " << media << endl;
    return 0;
}