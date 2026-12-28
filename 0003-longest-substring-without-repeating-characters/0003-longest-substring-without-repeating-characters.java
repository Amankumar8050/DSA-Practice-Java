class Solution {
    public int lengthOfLongestSubstring(String s) {
        int low = 0 ;
        int mxa = 0;
        HashSet<Character> map = new HashSet<>();
        for (int high = 0 ; high < s.length() ; high++) {
            char c = s.charAt(high); 
            while(map.contains(c) ) {
                map.remove(s.charAt(low));
                low++;
            }
            map.add(c);
            int curr_length = high - low+1;
            mxa = Math.max(mxa,curr_length);
        }
        
        return mxa;
    }
}