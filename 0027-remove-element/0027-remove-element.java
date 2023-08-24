class Solution {
    public int removeElement(int[] nums, int val) {
        // 인덱스 0 부터 비교를 시작한다.
        int index = 0;
        
        // nums 배열 전체를 반복한다.
        for(int i = 0; i < nums.length; i++){
            // 만약 nums[i] 가 val 값과 다르다면
            if(nums[i] != val){
                // 해당 위치를 nums[i]로 변경하고
                nums[index] = nums[i];
                // 변경할 위치를 다음 인덱스로 옮긴다.
                index++;
            }
        }
        // 가장 마지막으로 옮겨진 위치까지가 정리되어있는 배열의 길이이다.
        return index;
    }
}