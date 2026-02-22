#include <iostream>
#include <iomanip>
#include <string>
#include <cctype>

using namespace std;

int main() {
    int maiusculo;
    string frase;

    while (getline(cin,frase)) {
        maiusculo = 1;
        for (int i=0;i<frase.length();i++) {
            if (isalpha(frase[i]) && maiusculo) {
                frase[i] = toupper(frase[i]);
                maiusculo = 0;
            }
            else if (isalpha(frase[i]) && !maiusculo) {
                frase[i] = tolower(frase[i]);
                maiusculo = 1;
            }
        }
    cout << frase << endl;
    }
    return 0;
}