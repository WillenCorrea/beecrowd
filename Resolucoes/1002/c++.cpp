#include<iostream>
#include<iomanip>

using namespace std;

int main() {
    double raio,A;

    cout << fixed << setprecision(4);
    cin >> raio;
    A = 3.14159*(raio*raio);
    cout << "A=" <<  A << endl;
    return 0;
}