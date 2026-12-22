class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> mp = new HashMap<>();

        for(int num:nums){
            mp.put(num,mp.getOrDefault(num,0)+1);
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b)->b[1]-a[1]);

        for(Integer key:mp.keySet()){
            int val = mp.get(key);
            //System.out.println("Number "+key+" Freq"+val);
            maxHeap.offer(new int[]{key,val});
        }

        int[] result = new int[k];
        for(int i =0;i<k;i++){
            result[i] = maxHeap.poll()[0];
        }
        return result;
    }
}
