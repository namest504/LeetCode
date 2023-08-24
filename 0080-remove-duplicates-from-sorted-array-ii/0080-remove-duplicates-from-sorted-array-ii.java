class Solution {
    public int removeDuplicates(int[] nums) {
        int pos = 1;
        int sameCount = 0;
        for(int i = 1; i < nums.length; i++){
            if(nums[i - 1] == nums[i]) sameCount++;
            else sameCount = 0;
            
            if(sameCount < 2) nums[pos++] = nums[i];
        }
        return pos;
    }
}