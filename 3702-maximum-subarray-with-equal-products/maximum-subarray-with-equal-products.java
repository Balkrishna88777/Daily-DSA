class Solution {
    public int maxLength(int[] nums) {
        int n = nums.length;
        int ans = 0;

        for (int left = 0; left < n; left++) {

            int prod = 1;
            int g = 0;
            int l = 1;

            for (int right = left; right < n; right++) {

                prod *= nums[right];

                g = gcd(g, nums[right]);

                l = lcm(l, nums[right]);

                if (prod == g * l) {
                    ans = Math.max(ans, right - left + 1);
                }
            }
        }

        return ans;
    }

    public int gcd(int a, int b){
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public int lcm(int a, int b){
        return (a/gcd(a,b))*b;
    }
}