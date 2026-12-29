class Solution {
    public int characterReplacement(String s, int k) {
        int low = 0 ;
        int maxlen = 0 ;
        int maxfreq = 0 ;
        HashMap<Character , Integer> map = new HashMap<>();

        for(int high = 0 ; high < s.length(); high++) {
            char ch = s.charAt(high);
            map.put(ch , map.getOrDefault(ch , 0) + 1);

            maxfreq = Math.max(maxfreq , map.get(ch));

            while ((high - low + 1) - maxfreq > k) {
                char left = s.charAt(low);
                map.put(left , map.get(left) - 1);
                low++;
            }
            int windowlenght = high - low + 1 ;
            maxlen = Math.max(windowlenght,maxlen);
        }
        return maxlen;
    }
}