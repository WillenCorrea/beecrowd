#include <iostream>
#include <string>
#include <cctype>

using namespace std;

int main() {
    int rep;
    string texto,cripto;

    cin >> rep;
    cin.ignore();
    for (int i=0;i<rep;i++) {
        texto = "";
        cripto = "";
        getline(cin,texto);
        for (int j=0;j<texto.length();j++) {
        if (isalpha(texto[j]))       
            texto[j] = texto[j]+3;
        }
        for (int j=texto.length()-1;j>=0;j--) {
            cripto = cripto + texto[j];
        }
        for (int j=cripto.length()/2;j<cripto.length();j++) {
            cripto[j] = cripto[j]-1;
        }
        cout << cripto << endl;
    }
    return 0;
}