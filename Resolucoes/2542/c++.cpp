#include <iostream>

using namespace std;

int main() {
    int bm,bl,cm,cl,at,ba;
    int m[100][100],l[100][100];

    while (cin >> at) {
        cin >> bm >> bl;
        for (int i=0;i<bm;i++) {
            for (int j=0;j<at;j++) {
                cin >> m[i][j]; 
            }
        }
        for (int i=0;i<bl;i++) {
            for (int j=0;j<at;j++) {
                cin >> l[i][j]; 
            }
        }
        cin >> cm >> cl >> ba;
        cm--;
        cl--;
        ba--;
        if (m[cm][ba]>l[cl][ba]) {
            cout << "Marcos" << endl;
        }
        else if (m[cm][ba]<l[cl][ba]) {
            cout << "Leonardo" << endl;
        }
        else {
            cout << "Empate" << endl;
        }
    }
    return 0;
}