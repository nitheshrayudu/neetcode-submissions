class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Get all the list in int[] to get all anagrams/
        //
        HashMap<String, List<String>> hm = new HashMap<String, List<String>>();
        List<List<String>> result = new ArrayList<>();
        for(int i=0;i< strs.length;i++){
            
            int[] listArray = new int[26];

            for(char ch: strs[i].toCharArray()){
                listArray[ch - 'a']++;
            }

            String newString = Arrays.toString(listArray);

            if(hm.containsKey(newString)){
                List<String> gggg =hm.get(newString);
                gggg.add(strs[i]);
            } else{
                
                ArrayList<String> al = new ArrayList<String>();
                al.add(strs[i]);
                hm.put(newString,al);
            }
        }
        
        for(List<String> gg: hm.values()){
            result.add(gg);
        }
        return result;
    }
}
