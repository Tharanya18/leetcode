class Solution {
    public int longestMountain(int[] arr) {
        int i = 0 ; 
        int length = 0 ;
        int maxlen = 0;
        while(i < arr.length - 1){
            int start = i;
            boolean up =false;
            boolean down = false;
            while(i < arr.length -1 && (arr[i] < arr[i+1]))
            {
                up = true;
                i++;
            }
            if(up){
                while(i < arr.length-1 && (arr[i] >  arr[i+1])){
                    down = true;
                    i++;
                }
            }
            if(up && down){
                length = i - start+1;
                maxlen = Math.max(maxlen , length );
            }
            if(!up)
              i++;
        }
        return maxlen;
    }
}