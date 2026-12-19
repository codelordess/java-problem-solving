class Solution {
    public int[] topKFrequent(int[] nums, int k) {

    HashMap<Integer, Integer> count = new HashMap<>();

    for (int num: nums){
        count.put(num, count.getOrDefault(num, 0) + 1);
    }
    
    List <Integer>[] buckets = new List[nums.length + 1];

        for (int i = 0; i < buckets.length; i++){
            buckets[i] = new ArrayList<>();
        }

        for (int num: count.keySet()){
            int frequency = count.get(num);
            buckets[frequency].add(num);
        }
    
    int [] result = new int[k];
    int index = 0;

    for (int i = buckets.length -1; i >=0; i--){
        for (int num: buckets[i]){
            result[index] = num;
            index ++;

            if (index == k) {
            return result;
         }
       }
     }
     return result;
   }
}
