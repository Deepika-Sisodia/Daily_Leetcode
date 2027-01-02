// Last updated: 1/2/2027, 8:30:22 PM
1class Solution {
2    static final long MOD = 1000000007;
3    public int maximumPowerValue(int n) {
4        double max = -1;
5        int X = 1;
6        int Y = n-1;
7        
8        for(int x=0; x<n; x++){
9            int y = n - x;
10
11            double curr = y*Math.log(x);
12
13            if(curr > max){
14                max = curr;
15                X = x;
16                Y = y;
17            }
18        }
19
20        return (int) pow(X, Y);
21    }
22
23    private long pow(long x, int y){
24        long ans = 1;
25        while(y>0){
26            if(y%2 == 1){
27                ans = (ans*x)%MOD;
28            }
29
30            x = (x*x) % MOD;
31            y/=2;
32        }
33
34        return ans;
35    }
36}