#include <iostream>
#include <string>
#include <cctype>

using namespace std;

int main() {
    int certo = 0;
    string senha;

    while(!certo) {
        getline(cin,senha);
        if (senha=="2002")
            certo = 1;
        else
            cout << "Senha Invalida" << endl;
    }
    cout << "Acesso Permitido" << endl;
    return 0;
}