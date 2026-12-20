class Solution {
    private void swap(int[] nums, int i, int j){
        int val = nums[i];
        nums[i] = nums[j];
        nums[j] = val;
    }
    public int removeElement(int[] nums, int val) {
        int i = 0 ;
        int n = nums.length;
        for(;i<n;i++){
            if(nums[i]!=val)
                continue;
            int j = i+1;
            while(j<n && nums[j]==nums[i]){
                j++;
            }
            if(j==n)
                break;
            swap(nums,i,j);
        }
        return i;
    }
}