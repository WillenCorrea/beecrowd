#include<iostream>
#include<iomanip>

using namespace std;

int main() {
    string F = "AMO FAZER EXERCICIO NO URI";
    
    cout << "<" << F << ">" << endl;
    cout << "<" << setw(30) << F << ">" << endl;
    cout << "<" << setw(20) << F.substr(0,20) << ">" << endl;
    cout << "<" << setw(20) << F << ">" << endl;
    cout << "<" << setw(30) << left << F << ">" << endl;
    cout << "<" << setw(20) << F << ">" << endl;
    cout << "<" << setw(30) << right << F.substr(0,20) << ">" << endl;
    cout << "<" << setw(30) << left << F.substr(0,20) << ">" << endl;
    return 0;
}