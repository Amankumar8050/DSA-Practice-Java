
class Solution {
    public String minWindow(String s, String t) {

        if (s.length() < t.length()) {
            return "";
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : t.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int i = 0;
        // int j = 0;
        int required = t.length();

        int minLength = Integer.MAX_VALUE;
        int start = 0;

        for (int j = 0 ; j < s.length(); j++) {

            char ch = s.charAt(j);

            if (map.getOrDefault(ch, 0) > 0) {
                required--;
            }

            map.put(ch, map.getOrDefault(ch, 0) - 1);

            while (required == 0) {

                if (j - i + 1 < minLength) {
                    minLength = j - i + 1;
                    start = i;
                }

                char leftChar = s.charAt(i);

                map.put(leftChar, map.getOrDefault(leftChar, 0) + 1);

                if (map.get(leftChar) > 0) {
                    required++;
                }

                i++;
            }

            
        }

        return minLength == Integer.MAX_VALUE ? ""  : s.substring(start, start + minLength);
    }
}
