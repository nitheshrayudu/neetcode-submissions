class Solution {
    public boolean isAnagram(String s, String t) {
        int[] sArray = new int[26];
        int[] tArray = new int[26];

        if(s.length() != t.length()){
            return false;
        }

        for(int i=0;i< s.length();i++){
            sArray[s.charAt(i)-'a']++;
        }
        for(int j=0;j< t.length();j++){
            tArray[t.charAt(j)-'a']++;            
        }

        if(Arrays.equals(sArray, tArray)){
            return true;
        } else{
            return false;
        }
    }
}
