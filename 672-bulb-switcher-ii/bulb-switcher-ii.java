class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(3, n);

        int total = 1 << n;

        int possible = n * presses + 1;

        return Math.min(total, possible);
    }
}