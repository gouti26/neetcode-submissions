class Solution {
    private void swap(int[] nums, int i, int j){
        int val = nums[i];
        nums[i] = nums[j];
        nums[j] = val;
    }
    public void sortColors(int[] nums) {
        int n = nums.length;
        int left = 0;
        int right = n-1;
        int i = 0;
        while(i<=right){
            if(nums[i]==2){
                swap(nums,i,right);
                right--;
                continue;
            }
            if(nums[i]==0){
                swap(nums,i,left);
                left++;
            }
            i++;
        }
    }
}