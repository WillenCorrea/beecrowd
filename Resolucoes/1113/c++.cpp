#include <iostream>

using namespace std;

class Tupla{
    private:
        int X,Y;
    public:
        bool Ler();
        void Cresc_Descr();
};

bool Tupla::Ler(){
    cin >> X >> Y;
        if (X==Y)
            return false;
        else
            return true;
}

void Tupla::Cresc_Descr(){
    if (X<Y)
        cout << "Crescente" << endl;
    else
        cout << "Decrescente" << endl;
}

int main()
{
      Tupla a;
      while (a.Ler())
         a.Cresc_Descr(); 
}	