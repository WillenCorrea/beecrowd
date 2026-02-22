#include<iostream>
#include<iomanip>

using namespace std;

int main() {
    double a,b,x;

    cout << fixed << setprecision(5);
    cin >> a;
    cin >> b;
    x = ((a*3.5)+(b*7.5))/11;
    cout << "MEDIA = " << x << endl;
    return 0;
}