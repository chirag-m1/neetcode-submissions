class Solution {
    double pow(double x, long n) {
        if(n == 0) {
            return 1;
        }
        if(n % 2 == 0) {
            double half = pow(x, n/2);
            return half * half;
        }
        return x * pow(x, n-1);
    }
    public double myPow(double x, int n) {
        long N = n;
        if(n < 0) {
            return 1.0 / pow(x, -N);
        } 
        return pow(x, n);
    }
}
