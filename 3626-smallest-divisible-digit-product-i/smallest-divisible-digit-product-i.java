class Solution {
    public int smallestNumber(int n, int t) {
        int result = n;

        while (true) {
            int product = 1;
            int temp = result;

            while (temp > 0) {
                product *= temp % 10;
                temp /= 10;
            }

            if (product % t == 0) {
                return result;
            }

            result++;
        }
    }
}