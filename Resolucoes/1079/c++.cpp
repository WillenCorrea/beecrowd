#include <iostream>
#include <iomanip>

using namespace std;

class Media {
    private:
        double n1,n2,n3;
        int p1,p2,p3;
    public:
        void setPesos(int a,int b,int c);
        void setValores(double a,double b,double c);
        double media();
};

void Media::setPesos(int a,int b,int c) {
    p1 = a;
    p2 = b;
    p3 = c;
}

void Media::setValores(double a,double b,double c) {
    n1 = a;
    n2 = b;
    n3 = c;
}

double Media::media() {
    return (p1*n1 + p2*n2 + p3*n3)/(p1+p2+p3);
}

int main() {
    int N,i;
    Media m;
    cin >> N;
    m.setPesos(2,3,5);
    for(i=0;i<N;i++)
    {
	double v1,v2,v3;
	cin >> v1 >> v2 >> v3;
	m.setValores(v1,v2,v3);
        cout << fixed << setprecision(1) << m.media() << endl; 
    }
    return 0;
}