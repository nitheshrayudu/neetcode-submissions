class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hm = new HashMap<Integer, Integer>();
        int[] result = new int[2];
        int diff = 0;
        for(int i=0;i< nums.length; i++){
            //HashMap<diff, position>
            //
            diff = target - nums[i];
            // 4,0
            // 3,1
            // 2,2
            // 1,3
            System.out.println(diff);
            if(hm.containsKey(diff) && i!=0){
                System.out.println(hm.get(diff));
                System.out.println(i-1);
                result[0] = hm.get(diff);
                result[1] = i;
                return result;
            } else {
                System.out.println("ELSE");
                hm.put(nums[i], i);
                System.out.println(diff);
                System.out.println(i);
            }
        }
        return result;
    }
}
