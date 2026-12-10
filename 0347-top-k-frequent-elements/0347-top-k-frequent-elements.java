class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       HashMap<Integer , Integer > map = new HashMap<>();
       for( int i = 0 ; i < nums.length ; i++){
        map.put(nums[i] , map.getOrDefault(nums[i] , 0) +1);
       } 
       PriorityQueue<Map.Entry<Integer,Integer>>pq = new PriorityQueue<>(Map.Entry.comparingByValue(Comparator.reverseOrder()));
       pq.addAll(map.entrySet());
       int i =  0;
       int[] res = new int[k];
       while(!pq.isEmpty() && i <k){
         res[i] = pq.poll().getKey();
         i++;
       }
       return res;
    }
}