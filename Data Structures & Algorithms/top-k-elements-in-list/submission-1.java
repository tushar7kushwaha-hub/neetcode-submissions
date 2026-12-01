class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num: nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            list.add(new ArrayList<>());
        }
        for(int key : map.keySet()){
            int freq = map.get(key);
            list.get(freq).add(key);
        }
        int[] ans = new int[k];
        int idx=0;
        for(int i=list.size()-1;i>=0; i--){
            if(idx==k)break;
            for(int num : list.get(i)){
                ans[idx++]=num;
                if(idx==k)break;
            }
        }                       
        return ans;         
    }
}
