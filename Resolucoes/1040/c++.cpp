#include <iostream>
#include <iomanip>

using namespace std;

int main() {
    double n1,n2,n3,n4,media,rec;

    cout << fixed << setprecision(1);
    cin >> n1 >> n2 >> n3 >> n4;
    media = ((n1*2)+(n2*3)+(n3*4)+n4)/10;
    if (media >= 7.0)
        cout << "Media: " << media << endl << "Aluno aprovado." << endl;
    else if (media < 5.0)
        cout << "Media: " << media << endl << "Aluno reprovado." << endl;
    else {
        cout << "Media: " << media << endl << "Aluno em exame." << endl;
        cin >> rec;
        cout << "Nota do exame: " << rec << endl;
        media = (media + rec)/2;
        if (media >= 5)
            cout << "Aluno aprovado." << endl << "Media final: " << media << endl;
        else
            cout << "Aluno reprovado." << endl << "Media final: " << media << endl;
    }
    return 0;
}