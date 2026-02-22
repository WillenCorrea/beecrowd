#include <iostream>
#include <iomanip>

using namespace std;

int main() {
    int fat,num;

    cin >> fat;
    num = fat;
    for (int i=1;i<fat-1;i++) {
        num = num * (fat-i);
    }            
    cout << num << endl;
    return 0;
}