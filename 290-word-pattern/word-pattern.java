class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] temp = s.split(" ");
        int count = temp.length;
        int n = pattern.length();

        if (count != n) {
            return false;
        }

        Map<String, Character> mp = new HashMap<>();
        Set<Character> used = new HashSet<>();

        for (int i = 0; i < n; i++) {
            char ch = pattern.charAt(i);
            String word = temp[i];

            if (!mp.containsKey(word) && !used.contains(ch)) {
                used.add(ch);
                mp.put(word, ch);
            } else if (!Character.valueOf(ch).equals(mp.get(word))) {
                return false;
            }
        }

        return true;
    
    }
}