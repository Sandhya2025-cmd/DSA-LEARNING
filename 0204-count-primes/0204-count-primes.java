class Solution {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }
        boolean[] isComposite = new boolean[n];
        int count = 1;
        for (int i = 3; i * i < n; i += 2) {
            if (!isComposite[i]) {
                for (int j = i * i; j < n; j += i << 1) {
                    isComposite[j] = true;
                }
            }
        }
        for (int i = 3; i < n; i += 2) {
            if (!isComposite[i]) {
                count++;
            }
        }
        return count;
    }
}