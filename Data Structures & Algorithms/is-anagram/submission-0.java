class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> anagram_map = new HashMap<>();
        if(s.length()!=t.length()) return false;
        char[] str1 = s.toCharArray();
        char[] str2 = t.toCharArray();
        for(char ch : str1) 
        {
            anagram_map.put(ch, anagram_map.getOrDefault(ch, 0)+1);
        }
        for(char ch1:str2)
        {
            anagram_map.put(ch1, anagram_map.getOrDefault(ch1, 0)-1);
        }
        for(int val : anagram_map.values()) if (val != 0) return false;
     return true;
    }
   
}
