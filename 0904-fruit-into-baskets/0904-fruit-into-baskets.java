class Solution {
    public int totalFruit(int[] fruits) {
        int low = 0 ; 
        int max = -1;

        HashMap<Integer , Integer> map = new HashMap<>();

        for (int high = 0 ; high < fruits.length; high++) {
            int fr = fruits[high];
            map.put(fr, map.getOrDefault(fr , 0) +1);

            
        while (map.size() > 2) {
            int low_remove = fruits[low];
            map.put(low_remove , map.get(low_remove) - 1);

            if (map.get(low_remove) == 0) {
                map.remove(low_remove);
            }
            low++;
        
        }
        int curr = high - low+1;
        max = Math.max(max , curr);
        
        }
         
         return max;
    }
}