#include <iostream>
#include <string>
#include <cctype>

using namespace std;

int main() {
    string frase,cripto;
    int rep;

    cin >> rep;
    for (int i=0;i<rep;i++) {
        cripto.clear();
        cin >> frase;
        for (int j=frase.length();j>=0;j--) {
            if (islower(frase[j])) {
                cripto += frase[j];
            }
        }
        cout << cripto << endl;
    }
    return 0;
}