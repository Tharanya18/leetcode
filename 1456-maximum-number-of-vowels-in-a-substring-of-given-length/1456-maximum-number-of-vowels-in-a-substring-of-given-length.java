class Solution {
    public int maxVowels(String s, int k) {
        int left = 0 ;
        int maxlen = 0 ;
        int count = 0;
        for( int right = 0 ; right < s.length() ;right++){
            char ch = s.charAt(right);
            if(ch == 'a'|| ch == 'e' ||ch == 'i' || ch == 'o' || ch == 'u'){
                count++;
            }
            if(right - left +1 == k){
                maxlen = Math.max(maxlen , count);
                char leftch = s.charAt(left);
                if(leftch =='a'|| leftch == 'e' ||leftch == 'i' || leftch == 'o' || leftch == 'u' )
                   count--;
             left++;
            }
        }
        return maxlen;
    }
}