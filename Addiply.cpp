#include <bits/stdc++.h>
using namespace std;
void solve(){
  int a,b;
  cin >> a >> b;
  cout << a + b << " " << a * b << "\n";
}
int main() 
{
  int n;
  cin >> n;
  string ema;
  getline(cin,ema); //absolute
  for (int i = 0; i < n; i++){
    solve();
  }
}