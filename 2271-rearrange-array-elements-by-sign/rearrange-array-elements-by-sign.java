class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] pos = new int[nums.length/2];
        int[] neg = new int[nums.length/2];
        int[] ans = new int [nums.length];

        int p = 0;
        int n = 0;

        for(int i=0; i<nums.length; i++){
            if(nums[i] > 0){
                pos[p] = nums[i];
                p++;
            }else{
                neg[n] = nums[i];
                n++;
            }
        }

        int j=0;
        int k=0;

        for(int i=0;i<nums.length;i++){
            if(i % 2 == 0){
                ans[i] = pos[j];
                j++;
            }else{
                ans[i] = neg[k];
                k++;
            }
        }

        return ans;

    }
}