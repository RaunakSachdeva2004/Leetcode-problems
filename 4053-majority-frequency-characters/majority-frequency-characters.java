class Solution {
    public String majorityFrequencyGroup(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) freq[c - 'a']++;

        Map<Integer, Integer> groupSize = new HashMap<>();
        Map<Integer, List<Character>> groups = new HashMap<>();

        for (int i = 0; i < 26; i++) {
            if (freq[i] == 0) continue;
            int f = freq[i];
            groupSize.merge(f, 1, Integer::sum);
            groups.computeIfAbsent(f, k -> new ArrayList<>()).add((char)('a' + i));
        }

        int bestF = -1, bestSize = 0;
        for (int f : groups.keySet()) {
            int size = groupSize.get(f);
            if (size > bestSize || (size == bestSize && f > bestF)) {
                bestSize = size;
                bestF = f;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (char c : groups.get(bestF)) sb.append(c);
        return sb.toString();
    }
}