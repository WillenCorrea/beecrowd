#include<iostream>
#include<iomanip>

using namespace std;

int main() {
    double a,b,c,x;

    cout << fixed << setprecision(1);
    cin >> a;
    cin >> b;
    cin >> c;
    x = ((a*2)+(b*3)+(c*5))/10;
    cout << "MEDIA = " << x << endl;
    return 0;
}