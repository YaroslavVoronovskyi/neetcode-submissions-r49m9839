class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character, Integer> map1 = new HashMap<>();
        for (char character : s1.toCharArray()) {
            map1.put(character, map1.getOrDefault(character, 0) + 1);
        }

        int target = map1.size();
        for (int i = 0; i < s2.length(); i++) {
            Map<Character, Integer> map2 = new HashMap<>();
            int current = 0;
            for (int j = i; j < s2.length(); j++) {
                char character = s2.charAt(j);
                map2.put(character, map2.getOrDefault(character, 0) + 1);
                
                if (map1.getOrDefault(character, 0) < map2.get(character)) {
                    break;
                }
                if (map1.getOrDefault(character, 0) == map2.get(character)) {
                    current++;
                }
                if (current == target) {
                    return true;
                }
            } 
        }
        return false;
    }
}
