class Solution {
    public int tribonacci(int n) {
        if(n <2) {
            return n;
        }

        if(n<3) {
            return n-1;
        }
        int first = 0;
        int second = 1;
        int third = 1;

        for(int i=3;i<=n;i++) {
            int curr = first + second + third;
            first = second;
            second = third;
            third = curr;
        }

        return third;
    }
}