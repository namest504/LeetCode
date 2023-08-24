class Solution {
    public int removeDuplicates(int[] nums) {
        // 시작 인덱스는 0부터 시작한다.
        int pos = 0;
        // nums 배열의 전체를 일일이 반복한다.
        for(int i = 0; i < nums.length; i++){
            // 만약 시작 인덱스와 현재 반복중인 배열의 요소와 다르다면?
            
            if(nums[pos] != nums[i]){
                // 시작 인덱스 바로 다음 인덱스에 반복중인 배열의 요소를 이동시킨다.
                nums[++pos] = nums[i];
            }
        }
        // nums의 길이는 최소 0부터 시작되므로, 이동시킨 횟수가 유효한 배열의 총 길이이다.
        return pos + 1;
    }
}