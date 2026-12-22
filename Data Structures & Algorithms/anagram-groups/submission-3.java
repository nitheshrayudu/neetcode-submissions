class Solution {
        public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();

        for (String s : strs) {
            int[] count = getCharIntArray(s);
            String key = Arrays.toString(count);

            groups.putIfAbsent(key, new ArrayList<>());
            groups.get(key).add(s);
        }

        return new ArrayList<>(groups.values());
    }

    int[] getCharIntArray(String str){
        int[] car = new int[26];
        for(int i=0;i< str.length(); i++){
            car[str.charAt(i) - 'a']++;
        }
        return car;
    }
}
