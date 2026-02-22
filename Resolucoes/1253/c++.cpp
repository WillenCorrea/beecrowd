#include <iostream>
#include <string>

using namespace std;

int main() {
    int rep,cifra;
    string frase;
    
    cin >> rep;
    for (int i=0;i<rep;i++) {
        cin >> frase;
        cin >> cifra;
        for (int j=0;j<frase.length();j++) {
            frase[j] = 'A' + (frase[j] - 'A' - cifra + 26) % 26;
        }
    cout << frase << endl;
    }
    return 0;
}