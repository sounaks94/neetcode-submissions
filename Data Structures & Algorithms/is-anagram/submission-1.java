class Solution {
    public boolean isAnagram(String s, String t) {
        List<Character> s1 = s.chars().mapToObj(c -> (char) c).sorted()              .collect(Collectors.toCollection(LinkedList::new));

        List<Character> s2 = t.chars().mapToObj(c -> (char) c).sorted()             .collect(Collectors.toCollection(LinkedList::new));
        return s1.equals(s2);
    }
}
