#include <iostream>

using namespace std;

int main() {
    int num,j=0,k=0;
    int impar[5],par[5];

    for (int i=0;i<15;i++) {
        cin >> num;
        if (num%2==0) {
            par[j] = num;
            j++;
        }
        else {
            impar[k] = num;
            k++;
        }
        if (par[4]!=0) {
            for (int l=0;l<5;l++) {
                cout << "par[" << l << "] = " << par[l] << endl;
            }
            j = 0;
            for (int l=0;l<5;l++) {
                par[l] = 0;
            }
        }
        if (impar[4]!=0) {
            for (int l=0;l<5;l++) {
                cout << "impar[" << l << "] = " << impar[l] << endl;
            }
            k = 0;
            for (int l=0;l<5;l++) {
                impar[l] = 0;
            }
        }
    }
    for (int l=0;l<k;l++) {
        cout << "impar[" << l << "] = " << impar[l] << endl;
    }
     for (int l=0;l<j;l++) {
        cout << "par[" << l << "] = " << par[l] << endl;
    }
    return 0;
}