class Solution {
    public int titleToNumber(String columnTitle) {
        int len = columnTitle.length();
        int result = 0;
        for( int i = 0 ; i < len ; i++){
            char ch = columnTitle.charAt(i) ;
            int value = ch -'A' + 1;
            result = result * 26 + value;
        }
        return result;
    }
}