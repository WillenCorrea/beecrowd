#include<iostream>
#include<iomanip>

using namespace std;

int main() {
    
    cout << setw(39) << setfill('-') << "" << endl;
    cout << "|" << "x = 35" << setw(31) << setfill(' ') << "" << "|" << endl;
    cout << "|" << setw(37) << setfill(' ') << "" << "|" << endl;
    cout << "|" << setw(15) << setfill(' ') << "" << "x = 35" << setw(16) << setfill(' ') << "" << "|" << endl;
    cout << "|" << setw(37) << setfill(' ') << "" << "|" << endl;
    cout << "|" << setw(31) << setfill(' ') << "" << "x = 35" << "|" << endl;
    cout << setw(39) << setfill('-') << "" << endl;
    return 0;
}