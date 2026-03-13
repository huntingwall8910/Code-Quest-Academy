#include <bits/stdc++.h>
using namespace std;
void solve(){
  float v,x;
  char c;
  cin >> v >> c >> x;
  if (v>=x){
    cout << "SWERVE";
  } else if ((v * 5) >=x){
    cout << "BRAKE";
  } else {
    cout << "SAFE";
  }
  cout << "\n";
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