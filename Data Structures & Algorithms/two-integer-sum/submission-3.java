class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> mp = new HashMap<>();

        int[] res = new int[2];
        for(int i=0;i<nums.length;i++){
            int val = nums[i];
            if(mp.containsKey(val)){
                res[0] = mp.get(val);
                res[1] = i;
                break;
            }
            mp.put(target-val,i);
        }

        return res;
    }
}
