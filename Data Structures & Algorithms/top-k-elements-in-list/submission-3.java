class Solution {
    public int[] topKFrequent(int[] nums, int k)  {
        HashMap<Integer, Integer> map = new HashMap<>();

        int[] result = new int[k];

        for(int i=0;i< nums.length;i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        ArrayList<Integer> list = new ArrayList<>(map.keySet());

        list.sort((a,b)->Integer.compare(map.get(b),map.get(a)));

        for(int l=0;l< k;l++){
            result[l] = list.get(l);
        }
        
        return result;

    }
}
