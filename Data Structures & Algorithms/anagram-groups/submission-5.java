class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        HashMap<String, List<String>> hm = new HashMap<>();
         // getthe list of string        
         for(int i=0; i< strs.length;i++){
            int[] ss = new int[26];
            
            for(char ch: strs[i].toCharArray()){
                ss[ch - 'a']++;
            }
            String stringValue = Arrays.toString(ss);
            if(hm.containsKey(stringValue)){
                hm.get(stringValue).add(strs[i]);
            } else{
                List<String> listo = new ArrayList<String>();
                listo.add(strs[i]);
                hm.put(stringValue,listo);
            }
         }

        result.addAll(hm.values());
        return result;
    }
}
