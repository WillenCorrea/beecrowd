#include <iostream>

using namespace std;

class Vet{
    private:
        int v[20];
    public:
        void ler();
        void trocar();
        void mostrar();
};

void Vet::ler() {
    for (int i=0;i<20;i++) {
        cin >> v[i];
    }
}

void Vet::trocar() {
    int a;
    for (int i=0;i<10;i++) {
        a = v[i];
        v[i] = v[19-i];
        v[19-i] = a;
    }
}

void Vet::mostrar() {
    for (int i=0;i<20;i++) {
        cout << "N[" << i << "] = " << v[i] << endl;
    }
}

int main() { 
     Vet v;
     v.ler();
     v.trocar();
     v.mostrar();
     return 0;
}