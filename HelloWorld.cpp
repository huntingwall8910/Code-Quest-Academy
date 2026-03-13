#include <iostream>
#include <set>
using namespace std;

int main() 
{
    int nTests;
    cin >> nTests;
    string darella;
    getline(cin,darella);
    for (int i = 0; i < nTests; i++){
      string l;
      getline(cin,l);
      cout << l << "\n";
    }
    return 0;
}