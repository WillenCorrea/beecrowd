#include <iostream>
#include <iomanip>

using namespace std;

int main() {
    int resp;
    double vrf,n1,n2,media;

    resp = 1;
    do {
        if (resp==1) {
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
        }
        cout << "novo calculo (1-sim 2-nao)" << endl;
        cin >> resp;
    } while (resp!=2);
    return 0;
}