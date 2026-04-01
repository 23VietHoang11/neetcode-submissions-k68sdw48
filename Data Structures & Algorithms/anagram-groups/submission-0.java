class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> charCounterToAnagramGroupMap = new HashMap<>();

        for (String word: strs) {
            char[] counter = new char[40];
            for (char c: word.toCharArray()) {
                counter[c - 'a']++;
            }
            String key = Arrays.toString(counter);
            List<String> group = charCounterToAnagramGroupMap.getOrDefault(key, new ArrayList<>());
            group.add(word);
            charCounterToAnagramGroupMap.put(key, group);
        }
        return new ArrayList<>(charCounterToAnagramGroupMap.values());
    }
}
