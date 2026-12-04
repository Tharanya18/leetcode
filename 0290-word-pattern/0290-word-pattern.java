class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character, String> map = new HashMap<>();
        String[] str = s.split(" ");
        if(pattern.length() != str.length)
            return false;
        for(int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            String word = str[i];
            if(!map.containsKey(ch) && !map.containsValue(word)) {
                map.put(ch, word);
            }
            else if(!map.containsKey(ch) && map.containsValue(word)) {
                return false;
            }
            else if(map.containsKey(ch) && !map.get(ch).equals(word)) {
                return false;
            }
        }
        return true;
    }
}