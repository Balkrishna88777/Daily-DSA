class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int cand = 0;

        for(int i=0; i<nums.length; i++){
            if(count == 0){
                cand = nums[i];
            }
            
            if(nums[i] == cand){
                count += 1;
            }else{
                count -= 1;
            }
        }
        return cand;
    }
}