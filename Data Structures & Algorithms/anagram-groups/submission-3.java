class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> mp = new HashMap<>();
        
        for(String st:strs){
            char[] currentAr = st.toCharArray();
            Arrays.sort(currentAr);
            String current = String.valueOf(currentAr);

            if(mp.get(current)==null){
                mp.put(current,new ArrayList<>());
            }

            List<String> tempStr = mp.get(current);
            tempStr.add(st);
            mp.put(current,tempStr);
        }
        
        List<List<String>> res = new ArrayList<>();
        for(String key:mp.keySet()){
            List<String> val = mp.get(key);
            res.add(new ArrayList<>(val));
        }

        return res;
    }
}
