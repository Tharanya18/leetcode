class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int n = s.length();
        int k = p.length();
        List<Integer> list = new ArrayList<>();
        int[] pfreq = new int[26];
        int[] winfreq = new int[26];
        int left = 0;
        if( k > n){
           return list;
        }
        for( int i = 0 ; i < k ; i++){
            pfreq[p.charAt(i) -'a']++;
        }
        for( int right = 0 ; right < n ; right++ ){
            char ch = s.charAt(right);
            winfreq[ch-'a']++;
            if(right - left+1 == k){
                if(Arrays.equals(pfreq , winfreq))
                    list.add(left);
                char chleft = s.charAt(left);
                winfreq[chleft-'a']--;
                left++;
            }
        }
        return list;
    }
}