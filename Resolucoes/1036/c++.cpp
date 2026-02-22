#include <iostream>
#include <iomanip>
#include <cmath>

using namespace std;

class Bhaskara{
    private:
        double a,b,c,d;
    public:
        void ler();
        double delta();
        bool Eq2Grau();
        double raiz1();
        double raiz2();
};

void Bhaskara::ler() {
    cin >> a >> b >> c;
}

double Bhaskara::delta() {
    d = (pow(b,2))-4*a*c;
    return d;
}

bool Bhaskara::Eq2Grau() {
    if (a==0)
        return false;
    else
        return true;
}

double Bhaskara::raiz1() {
    return ((b*-1)+(sqrt(d)))/(2*a);
}

double Bhaskara::raiz2() {
    return ((b*-1)-(sqrt(d)))/(2*a);
}

int main() { 
    Bhaskara B;
    B.ler();
    if (B.delta()<0 || !B.Eq2Grau())
      cout << "Impossivel calcular" << endl;
    else {
      cout << fixed << setprecision(5);
      cout << "R1 = " << B.raiz1() << endl;
      cout << "R2 = " << B.raiz2() << endl;
    }
    return 0;
}