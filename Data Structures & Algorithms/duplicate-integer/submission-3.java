class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> hm = new HashMap<Integer, Integer>();
        for(int i=0; i< nums.length;i++){
            if(hm.containsKey(nums[i])){

            } else {
                hm.put(nums[i],1);
            }
        }

        if(hm.size() < nums.length){
            return true;
        } else {
            return false;
        }
    }
}