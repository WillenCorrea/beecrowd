#include <iostream>

using namespace std;

int main() {
    int rep,a;
    long fib[100];

    fib[0] = 0;
    fib[1] = 1;
    for (int i=2;i<61;i++) {
        fib[i] = fib[i-1] + fib[i-2];
    }
    cin >> rep;
    for (int i=0;i<rep;i++) {
        cin >> a;
        cout << "Fib(" << a << ") = " << fib[a] << endl;
    }
    return 0;
}