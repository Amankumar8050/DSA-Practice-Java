class Solution {
    public int characterReplacement(String s, int k) {
        int low = 0 ; 
        int max_frequency = 0 ;
        int res = 0 ;
        int freq[] = new int[256];

        for (int high = 0 ; high < s.length(); high++) {
            freq[s.charAt(high)]++;
            max_frequency = Math.max(max_frequency , freq[s.charAt(high)]);

            while((high - low + 1) - max_frequency > k) {
                freq[s.charAt(low)]--;
                low++;
            }
            res = Math.max(res , (high - low + 1));
        }
        return res;
    }
}